package br.com.printverse.util;
public final class Html {
 private Html(){}
 public static String esc(Object v){
  if(v==null)return "";
  return v.toString().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#39;");
 }
 /** Aceita endereço http(s) ou caminho interno do site (sem outros esquemas). */
 public static boolean caminhoValido(String c){
  return c.startsWith("https://")||c.startsWith("http://")||(!c.contains(":")&&!c.startsWith("//")&&!c.contains("..")&&!c.toUpperCase().startsWith("WEB-INF"));
 }
 public static String link(String contexto,String caminho){
  if(caminho==null||caminho.isBlank()||!caminhoValido(caminho))return esc(contexto+"/img/sem-imagem.svg");
  if(caminho.startsWith("http"))return esc(caminho);
  return esc(contexto+"/"+(caminho.startsWith("/")?caminho.substring(1):caminho));
 }
 public static String preco(java.math.BigDecimal v){
  return v==null?"":java.text.NumberFormat.getCurrencyInstance(java.util.Locale.forLanguageTag("pt-BR")).format(v);
 }
}
