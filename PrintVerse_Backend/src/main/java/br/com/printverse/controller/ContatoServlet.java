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

@WebServlet("/contato")
public class ContatoServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  q.getRequestDispatcher("/WEB-INF/views/contato.jsp").forward(q,s);
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   new ContatoDAO().salvar(Form.texto(q,"nome",120,true),Form.texto(q,"email",180,true),Form.texto(q,"assunto",160,true),Form.texto(q,"mensagem",5000,true));
   s.sendRedirect(q.getContextPath()+"/contato?ok=1");
  }catch(IllegalArgumentException e){s.sendError(400,e.getMessage());}
  catch(SQLException e){throw new ServletException(e);}
 }
}
