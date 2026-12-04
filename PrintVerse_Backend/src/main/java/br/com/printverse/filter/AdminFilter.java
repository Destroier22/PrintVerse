package br.com.printverse.filter;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebFilter(urlPatterns={"/admin/*"})
public class AdminFilter implements Filter {
 public void doFilter(ServletRequest a,ServletResponse b,FilterChain c)throws IOException,ServletException{
  HttpServletRequest q=(HttpServletRequest)a;HttpServletResponse s=(HttpServletResponse)b;
  if(!"/admin/login".equals(q.getServletPath())){
   HttpSession h=q.getSession(false);
   if(h==null||h.getAttribute("adminId")==null){s.sendRedirect(q.getContextPath()+"/admin/login");return;}
   s.setHeader("Cache-Control","no-store");
  }
  c.doFilter(a,b);
 }
}
