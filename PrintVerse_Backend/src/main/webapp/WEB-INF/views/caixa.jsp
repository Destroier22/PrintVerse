<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,br.com.printverse.util.Html,br.com.printverse.dao.ProjetoDAO.Projeto,br.com.printverse.dao.CategoriaDAO.Categoria,br.com.printverse.dao.ImagemProjetoDAO.Imagem,br.com.printverse.dao.ContatoDAO.Mensagem,br.com.printverse.dao.SolicitacaoCompraDAO.Solicitacao" %>
<% String ctx=request.getContextPath(); String csrf=Html.esc(session.getAttribute("csrf")); boolean logado=session.getAttribute("adminId")!=null; %>
<!DOCTYPE html>
<html lang="pt-BR">
<head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>PrintVerse</title><link rel="stylesheet" href="<%=ctx%>/css/estilo.css"></head>
<body>
<header><a class="logo" href="<%=ctx%>/inicio">Print<span>Verse</span></a>
<nav><a href="<%=ctx%>/inicio">Início</a><a href="<%=ctx%>/projetos">Catálogo</a><a href="<%=ctx%>/sobre.jsp">Sobre Nós</a><a href="<%=ctx%>/contato">Contato</a><a class="admin" href="<%=ctx%>/admin/painel">Área Admin</a></nav></header>
<main>
<div class="filtros"><a href="<%=ctx%>/admin/painel">Projetos</a><a href="<%=ctx%>/admin/caixa">Mensagens e solicitações</a>
<form method="post" action="<%=ctx%>/admin/logout"><input type="hidden" name="csrf" value="<%=csrf%>"><button class="botao laranja">Sair</button></form></div>
<section class="caixa larga"><h1>Mensagens de contato</h1>
<table><tr><th>Nome</th><th>E-mail</th><th>Assunto</th><th>Mensagem</th><th>Situação</th></tr>
<% for(Mensagem m:(List<Mensagem>)request.getAttribute("mensagens")){ %>
<tr><td><%=Html.esc(m.nome())%></td><td><%=Html.esc(m.email())%></td><td><%=Html.esc(m.assunto())%></td><td><%=Html.esc(m.texto())%></td>
<td><% if(m.lida()){ %>Lida<% } else { %><form method="post" action="<%=ctx%>/admin/caixa"><input type="hidden" name="csrf" value="<%=csrf%>"><input type="hidden" name="id" value="<%=m.id()%>"><button name="acao" value="lida">Marcar como lida</button></form><% } %></td></tr>
<% } %></table>
<h1>Solicitações de compra</h1>
<table><tr><th>Projeto (ID)</th><th>Nome</th><th>E-mail</th><th>Telefone</th><th>Mensagem</th><th>Status</th></tr>
<% for(Solicitacao x:(List<Solicitacao>)request.getAttribute("solicitacoes")){ %>
<tr><td><%=x.projeto()%></td><td><%=Html.esc(x.nome())%></td><td><%=Html.esc(x.email())%></td><td><%=Html.esc(x.telefone())%></td><td><%=Html.esc(x.mensagem())%></td>
<td><form method="post" action="<%=ctx%>/admin/caixa"><input type="hidden" name="csrf" value="<%=csrf%>"><input type="hidden" name="id" value="<%=x.id()%>"><select name="status"><% for(String st:new String[]{"NOVA","RESPONDIDA","CONCLUIDA"}){ %><option <%=st.equals(x.status())?"selected":""%>><%=st%></option><% } %></select><button>Salvar</button></form></td></tr>
<% } %></table></section>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
