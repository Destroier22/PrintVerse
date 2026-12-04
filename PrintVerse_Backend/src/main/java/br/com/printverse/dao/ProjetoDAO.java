package br.com.printverse.dao;
import br.com.printverse.util.ConnectionFactory;import java.sql.*;import java.util.*;import java.math.BigDecimal;
public class ProjetoDAO {
 public record Projeto(int id,int categoria,int administrador,String titulo,String resumo,String descricao,String finalidade,String aplicacao,String tipo,BigDecimal preco,String download,String capa,boolean destaque,boolean publicado){}
 private Projeto map(ResultSet r)throws SQLException{return new Projeto(r.getInt("id_projeto"),r.getInt("id_categoria"),r.getInt("id_administrador"),r.getString("titulo"),r.getString("descricao_curta"),r.getString("descricao_completa"),r.getString("finalidade"),r.getString("aplicacao_pratica"),r.getString("tipo_acesso"),r.getBigDecimal("preco"),r.getString("arquivo_download"),r.getString("imagem_capa"),r.getBoolean("destaque"),r.getBoolean("publicado"));}
 public List<Projeto> listar(boolean somentePublicados)throws SQLException{
  List<Projeto> l=new ArrayList<>();String q="SELECT * FROM projeto "+(somentePublicados?"WHERE publicado=TRUE ":"")+"ORDER BY data_criacao DESC";
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet r=p.executeQuery()){while(r.next())l.add(map(r));}return l;
 }
 public Projeto buscar(int id)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM projeto WHERE id_projeto=?")){
   p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}
  }
 }
 public int inserir(Projeto p)throws SQLException{
  validar(p);String q="INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,descricao_completa,finalidade,aplicacao_pratica,tipo_acesso,preco,arquivo_download,imagem_capa,destaque,publicado) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement s=c.prepareStatement(q,Statement.RETURN_GENERATED_KEYS)){
   preencher(s,p);s.executeUpdate();try(ResultSet r=s.getGeneratedKeys()){if(r.next())return r.getInt(1);}
  }throw new SQLException("Falha ao inserir projeto.");
 }
 public boolean atualizar(int id,Projeto p)throws SQLException{
  validar(p);String q="UPDATE projeto SET id_categoria=?,id_administrador=?,titulo=?,descricao_curta=?,descricao_completa=?,finalidade=?,aplicacao_pratica=?,tipo_acesso=?,preco=?,arquivo_download=?,imagem_capa=?,destaque=?,publicado=? WHERE id_projeto=?";
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement s=c.prepareStatement(q)){preencher(s,p);s.setInt(14,id);return s.executeUpdate()>0;}
 }
 private void preencher(PreparedStatement s,Projeto p)throws SQLException{
  s.setInt(1,p.categoria());s.setInt(2,p.administrador());s.setString(3,p.titulo());s.setString(4,p.resumo());s.setString(5,p.descricao());s.setString(6,p.finalidade());s.setString(7,p.aplicacao());s.setString(8,p.tipo());
  if(p.preco()==null)s.setNull(9,Types.DECIMAL);else s.setBigDecimal(9,p.preco());
  s.setString(10,p.download());s.setString(11,p.capa());s.setBoolean(12,p.destaque());s.setBoolean(13,p.publicado());
 }
 private void validar(Projeto p){
  if(p.titulo()==null||p.titulo().isBlank())throw new IllegalArgumentException("Título obrigatório.");
  if(!List.of("GRATUITO","PAGO").contains(p.tipo()))throw new IllegalArgumentException("Tipo de acesso inválido.");
  if("PAGO".equals(p.tipo())&&(p.preco()==null||p.preco().signum()<=0))throw new IllegalArgumentException("Projeto pago exige preço positivo.");
  if("GRATUITO".equals(p.tipo())&&p.preco()!=null&&p.preco().signum()>0)throw new IllegalArgumentException("Projeto gratuito não pode ter preço.");
 }
 public boolean excluir(int id)throws SQLException{
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM projeto WHERE id_projeto=?")){p.setInt(1,id);return p.executeUpdate()>0;}
 }
}