package br.com.printverse.dao;
import br.com.printverse.util.ConnectionFactory;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;
public class AdminDAO {
 public record Admin(int id,String nome,String email){}
 public Admin login(String email,String senha)throws SQLException{
  String q="SELECT id_administrador,nome,email,senha_hash FROM administrador WHERE email=? AND ativo=TRUE";
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(q)){
   p.setString(1,email);try(ResultSet r=p.executeQuery()){
    if(r.next()&&BCrypt.checkpw(senha,r.getString("senha_hash")))
     return new Admin(r.getInt(1),r.getString(2),r.getString(3));
   }
  }return null;
 }
 public int criar(String nome,String email,String senha)throws SQLException{
  String hash=BCrypt.hashpw(senha,BCrypt.gensalt(12));
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(
   "INSERT INTO administrador(nome,email,senha_hash) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS)){
   p.setString(1,nome);p.setString(2,email);p.setString(3,hash);p.executeUpdate();
   try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
  }throw new SQLException("Não foi possível criar administrador.");
 }
}