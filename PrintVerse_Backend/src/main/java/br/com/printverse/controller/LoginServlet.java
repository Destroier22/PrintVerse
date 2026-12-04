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

@WebServlet("/admin/login")
public class LoginServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q,s);
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  String email=q.getParameter("email"),senha=q.getParameter("senha");
  try{
   AdminDAO.Admin a=email==null||senha==null?null:new AdminDAO().login(email.trim(),senha);
   if(a==null){s.sendRedirect(q.getContextPath()+"/admin/login?erro=1");return;}
   HttpSession antiga=q.getSession(false);if(antiga!=null)antiga.invalidate();
   HttpSession h=q.getSession(true);h.setAttribute("adminId",a.id());h.setAttribute("adminNome",a.nome());h.setMaxInactiveInterval(1800);
   s.sendRedirect(q.getContextPath()+"/admin/painel");
  }catch(SQLException e){throw new ServletException("Erro no login.",e);}
 }
}
