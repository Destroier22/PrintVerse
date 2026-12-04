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

@WebServlet("/inicio")
public class HomeServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   List<Projeto> todos=new ProjetoDAO().listar(true);
   List<Projeto> destaques=todos.stream().filter(Projeto::destaque).limit(6).toList();
   q.setAttribute("projetos",destaques.isEmpty()?todos.stream().limit(6).toList():destaques);
   q.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(q,s);
  }catch(SQLException e){throw new ServletException(e);}
 }
}
