package br.com.printverse.dao;
import br.com.printverse.util.ConnectionFactory;import java.sql.*;import java.util.*;
public class SolicitacaoCompraDAO {
 public record Solicitacao(int id,int projeto,String nome,String email,String telefone,String mensagem,String status,Timestamp data){}
 public int salvar(int projeto,String nome,String email,String telefone,String mensagem)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO solicitacao_compra(id_projeto,nome,email,telefone,mensagem) VALUES(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
   p.setInt(1,projeto);p.setString(2,nome);p.setString(3,email);p.setString(4,telefone);p.setString(5,mensagem);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
  }throw new SQLException("Falha ao registrar solicitação.");
 }
 public List<Solicitacao> listar()throws SQLException{
  List<Solicitacao> l=new ArrayList<>();try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM solicitacao_compra ORDER BY data_solicitacao DESC");ResultSet r=p.executeQuery()){
   while(r.next())l.add(new Solicitacao(r.getInt("id_solicitacao"),r.getInt("id_projeto"),r.getString("nome"),r.getString("email"),r.getString("telefone"),r.getString("mensagem"),r.getString("status"),r.getTimestamp("data_solicitacao")));
  }return l;
 }
 public boolean atualizarStatus(int id,String status)throws SQLException{
  if(!List.of("NOVA","RESPONDIDA","CONCLUIDA").contains(status))throw new IllegalArgumentException("Status inválido.");
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("UPDATE solicitacao_compra SET status=? WHERE id_solicitacao=?")){p.setString(1,status);p.setInt(2,id);return p.executeUpdate()>0;}
 }
}