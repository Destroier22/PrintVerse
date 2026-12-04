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

@WebServlet("/admin/logout")
public class LogoutServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException{
  HttpSession h=q.getSession(false);if(h!=null)h.invalidate();
  s.sendRedirect(q.getContextPath()+"/admin/login");
 }
}
