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

@WebServlet("/admin/caixa")
public class CaixaServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   q.setAttribute("mensagens",new ContatoDAO().listar());
   q.setAttribute("solicitacoes",new SolicitacaoCompraDAO().listar());
   q.getRequestDispatcher("/WEB-INF/views/caixa.jsp").forward(q,s);
  }catch(SQLException e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   int id=Integer.parseInt(q.getParameter("id"));
   if("lida".equals(q.getParameter("acao")))new ContatoDAO().marcarLida(id);
   else new SolicitacaoCompraDAO().atualizarStatus(id,Form.texto(q,"status",12,true));
   s.sendRedirect(q.getContextPath()+"/admin/caixa");
  }catch(IllegalArgumentException e){s.sendError(400,"Dados inválidos.");}
  catch(SQLException e){throw new ServletException(e);}
 }
}
