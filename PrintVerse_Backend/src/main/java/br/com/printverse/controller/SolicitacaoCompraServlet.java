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

@WebServlet("/solicitacoes-compra")
public class SolicitacaoCompraServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   int id=Integer.parseInt(q.getParameter("id_projeto"));
   Projeto p=new ProjetoDAO().buscar(id);
   if(p==null||!p.publicado()||!"PAGO".equals(p.tipo())){s.sendError(400,"Projeto indisponível para solicitação.");return;}
   new SolicitacaoCompraDAO().salvar(id,Form.texto(q,"nome",120,true),Form.texto(q,"email",180,true),Form.texto(q,"telefone",30,false),Form.texto(q,"mensagem",5000,false));
   s.sendRedirect(q.getContextPath()+"/projetos?id="+id+"&ok=1");
  }catch(IllegalArgumentException e){s.sendError(400,"Dados inválidos.");}
  catch(SQLException e){throw new ServletException(e);}
 }
}
