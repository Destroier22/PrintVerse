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

@WebServlet("/projetos")
public class ProjetoServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   ProjetoDAO dao=new ProjetoDAO();String id=q.getParameter("id");
   q.setAttribute("categorias",new CategoriaDAO().listar());
   if(id!=null&&!id.isBlank()){
    Projeto p=dao.buscar(Integer.parseInt(id));
    if(p==null||!p.publicado()){s.sendError(404);return;}
    q.setAttribute("projeto",p);q.setAttribute("imagens",new ImagemProjetoDAO().listar(p.id()));
    q.getRequestDispatcher("/WEB-INF/views/detalhe.jsp").forward(q,s);return;
   }
   String cat=q.getParameter("categoria"),tipo=q.getParameter("tipo"),busca=q.getParameter("busca");
   int categoria=cat==null||cat.isBlank()?0:Integer.parseInt(cat);
   String termo=busca==null?"":busca.trim().toLowerCase();
   q.setAttribute("projetos",dao.listar(true).stream()
    .filter(p->categoria==0||p.categoria()==categoria)
    .filter(p->tipo==null||tipo.isBlank()||p.tipo().equals(tipo))
    .filter(p->p.titulo().toLowerCase().contains(termo))
    .toList());
   q.getRequestDispatcher("/WEB-INF/views/catalogo.jsp").forward(q,s);
  }catch(NumberFormatException e){s.sendError(400,"Parâmetro inválido.");}
  catch(SQLException e){throw new ServletException(e);}
 }
}
