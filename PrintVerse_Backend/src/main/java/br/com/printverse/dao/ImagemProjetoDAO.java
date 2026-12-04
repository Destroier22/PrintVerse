package br.com.printverse.dao;
import br.com.printverse.util.ConnectionFactory;import java.sql.*;import java.util.*;
public class ImagemProjetoDAO {
 public record Imagem(int id,int projeto,String caminho,String legenda,int ordem){}
 public int inserir(int projeto,String caminho,String legenda,int ordem)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO imagem_projeto(id_projeto,caminho_imagem,legenda,ordem) VALUES(?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
   p.setInt(1,projeto);p.setString(2,caminho);p.setString(3,legenda);p.setInt(4,ordem);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
  }throw new SQLException("Falha ao salvar imagem.");
 }
 public List<Imagem> listar(int projeto)throws SQLException{
  List<Imagem> l=new ArrayList<>();try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM imagem_projeto WHERE id_projeto=? ORDER BY ordem")){
   p.setInt(1,projeto);try(ResultSet r=p.executeQuery()){while(r.next())l.add(new Imagem(r.getInt("id_imagem"),r.getInt("id_projeto"),r.getString("caminho_imagem"),r.getString("legenda"),r.getInt("ordem")));}
  }return l;
 }
 public boolean excluir(int id)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM imagem_projeto WHERE id_imagem=?")){p.setInt(1,id);return p.executeUpdate()>0;}
 }
}