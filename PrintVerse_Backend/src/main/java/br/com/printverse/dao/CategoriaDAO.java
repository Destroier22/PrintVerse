package br.com.printverse.dao;
import br.com.printverse.util.ConnectionFactory;
import java.sql.*;import java.util.*;
public class CategoriaDAO {
 public record Categoria(int id,String nome,String descricao){}
 public List<Categoria> listar()throws SQLException{
  List<Categoria> l=new ArrayList<>();
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM categoria ORDER BY nome");ResultSet r=p.executeQuery()){
   while(r.next())l.add(new Categoria(r.getInt("id_categoria"),r.getString("nome"),r.getString("descricao")));
  }return l;
 }
 public int inserir(String nome,String descricao)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO categoria(nome,descricao) VALUES(?,?)",Statement.RETURN_GENERATED_KEYS)){
   p.setString(1,nome);p.setString(2,descricao);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
  }throw new SQLException("Falha ao inserir categoria.");
 }
 public boolean excluir(int id)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM categoria WHERE id_categoria=?")){
   p.setInt(1,id);return p.executeUpdate()>0;
  }
 }
}