package br.com.printverse.util;
import br.com.printverse.dao.AdminDAO;
import java.io.Console;
import java.sql.SQLException;
/** Cria um administrador pelo terminal. A senha não fica gravada no código. */
public class CriarAdmin {
 public static void main(String[] args)throws SQLException{
  Console c=System.console();
  if(c==null){System.err.println("Execute em um terminal interativo.");return;}
  String nome=c.readLine("Nome: "),email=c.readLine("E-mail: ");
  char[] senha=c.readPassword("Senha (mínimo 8 caracteres): ");
  if(nome==null||nome.isBlank()||email==null||email.isBlank()||senha==null||senha.length<8){System.err.println("Dados inválidos.");return;}
  new AdminDAO().criar(nome.trim(),email.trim(),new String(senha));
  System.out.println("Administrador criado.");
 }
}
