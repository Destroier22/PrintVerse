package br.com.printverse.dao;
import br.com.printverse.util.ConnectionFactory;import java.sql.*;import java.util.*;
public class ContatoDAO {
 public record Mensagem(int id,String nome,String email,String assunto,String texto,boolean lida,Timestamp data){}
 public int salvar(String nome,String email,String assunto,String texto)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO contato_mensagem(nome,email,assunto,mensagem) VALUES(?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
   p.setString(1,nome);p.setString(2,email);p.setString(3,assunto);p.setString(4,texto);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
  }throw new SQLException("Falha ao salvar mensagem.");
 }
 public List<Mensagem> listar()throws SQLException{
  List<Mensagem> l=new ArrayList<>();try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM contato_mensagem ORDER BY data_envio DESC");ResultSet r=p.executeQuery()){
   while(r.next())l.add(new Mensagem(r.getInt("id_mensagem"),r.getString("nome"),r.getString("email"),r.getString("assunto"),r.getString("mensagem"),r.getBoolean("lida"),r.getTimestamp("data_envio")));
  }return l;
 }
 public boolean marcarLida(int id)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("UPDATE contato_mensagem SET lida=TRUE WHERE id_mensagem=?")){p.setInt(1,id);return p.executeUpdate()>0;}
 }
}