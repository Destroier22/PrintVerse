package br.com.printverse.controller;
import br.com.printverse.dao.*;
import br.com.printverse.dao.ProjetoDAO.Projeto;
import br.com.printverse.util.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

@WebServlet("/admin/projeto")
public class AdminProjetoServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   String id=q.getParameter("id");
   if(id!=null){
    Projeto p=new ProjetoDAO().buscar(Integer.parseInt(id));
    if(p==null){s.sendError(404);return;}
    q.setAttribute("projeto",p);q.setAttribute("imagens",new ImagemProjetoDAO().listar(p.id()));
   }
   q.setAttribute("categorias",new CategoriaDAO().listar());
   q.getRequestDispatcher("/WEB-INF/views/formulario.jsp").forward(q,s);
  }catch(NumberFormatException e){s.sendError(400,"ID inválido.");}
  catch(SQLException e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  String painel=q.getContextPath()+"/admin/painel";
  try{
   ProjetoDAO dao=new ProjetoDAO();
   String idTexto=q.getParameter("id");
   int id=idTexto==null||idTexto.isBlank()?0:Integer.parseInt(idTexto);
   if("excluir".equals(q.getParameter("acao"))){
    try{dao.excluir(id);}
    catch(SQLIntegrityConstraintViolationException e){s.sendRedirect(painel+"?erro=vinculo");return;}
    s.sendRedirect(painel+"?ok=1");return;
   }
   String tipo=Form.texto(q,"tipo",10,true);
   String preco=Form.texto(q,"preco",12,false);
   BigDecimal valor="PAGO".equals(tipo)&&preco!=null?new BigDecimal(preco.replace(",",".")):null;
   String download="GRATUITO".equals(tipo)?caminho(Form.texto(q,"download",500,false)):null;
   Projeto p=new Projeto(id,Integer.parseInt(q.getParameter("categoria")),(Integer)q.getSession().getAttribute("adminId"),
    Form.texto(q,"titulo",160,true),Form.texto(q,"resumo",255,true),Form.texto(q,"descricao",5000,false),
    Form.texto(q,"finalidade",5000,false),Form.texto(q,"aplicacao",5000,false),tipo,valor,download,
    caminho(Form.texto(q,"capa",500,false)),q.getParameter("destaque")!=null,q.getParameter("publicado")!=null);
   List<String> extras=new ArrayList<>();
   String lista=Form.texto(q,"imagens",5000,false);
   if(lista!=null)for(String linha:lista.split("\\R"))if(!linha.isBlank())extras.add(caminho(linha.trim()));
   if(id==0)id=dao.inserir(p);else if(!dao.atualizar(id,p)){s.sendError(404);return;}
   ImagemProjetoDAO imagens=new ImagemProjetoDAO();
   for(ImagemProjetoDAO.Imagem i:imagens.listar(id))imagens.excluir(i.id());
   for(int n=0;n<extras.size();n++)imagens.inserir(id,extras.get(n),null,n+1);
   s.sendRedirect(painel+"?ok=1");
  }catch(IllegalArgumentException e){s.sendError(400,"Dados inválidos: "+e.getMessage());}
  catch(SQLException e){throw new ServletException(e);}
 }
 private String caminho(String c){
  if(c!=null&&(c.length()>500||!Html.caminhoValido(c)))throw new IllegalArgumentException("Caminho de arquivo inválido.");
  return c;
 }
}
