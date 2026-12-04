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

@WebServlet("/admin/painel")
public class PainelServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{
   q.setAttribute("projetos",new ProjetoDAO().listar(false));
   q.setAttribute("categorias",new CategoriaDAO().listar());
   q.getRequestDispatcher("/WEB-INF/views/painel.jsp").forward(q,s);
  }catch(SQLException e){throw new ServletException(e);}
 }
}
