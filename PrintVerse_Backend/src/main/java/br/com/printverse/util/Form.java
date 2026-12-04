package br.com.printverse.util;
import jakarta.servlet.http.HttpServletRequest;
public final class Form {
 private Form(){}
 public static String texto(HttpServletRequest q,String nome,int maximo,boolean obrigatorio){
  String v=q.getParameter(nome);v=v==null?"":v.trim();
  if(obrigatorio&&v.isEmpty())throw new IllegalArgumentException("Preencha o campo "+nome+".");
  if(v.length()>maximo)throw new IllegalArgumentException("O campo "+nome+" é longo demais.");
  return v.isEmpty()?null:v;
 }
}
