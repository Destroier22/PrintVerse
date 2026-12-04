package br.com.printverse.filter;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.UUID;
/** Define UTF-8 e exige o token da sessão em todo envio de formulário. */
@WebFilter(urlPatterns={"/*"})
public class CsrfFilter implements Filter {
 public void doFilter(ServletRequest a,ServletResponse b,FilterChain c)throws IOException,ServletException{
  HttpServletRequest q=(HttpServletRequest)a;HttpServletResponse s=(HttpServletResponse)b;
  q.setCharacterEncoding("UTF-8");
  HttpSession h=q.getSession(true);
  String token=(String)h.getAttribute("csrf");
  if(token==null){token=UUID.randomUUID().toString();h.setAttribute("csrf",token);}
  if("POST".equals(q.getMethod())&&!token.equals(q.getParameter("csrf"))){s.sendError(403,"Formulário expirado. Volte, recarregue a página e tente de novo.");return;}
  c.doFilter(a,b);
 }
}
