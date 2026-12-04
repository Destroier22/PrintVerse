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
<% Projeto p=(Projeto)request.getAttribute("projeto"); %>
<section class="caixa">
<h1><%=Html.esc(p.titulo())%></h1>
<% for(Categoria c:(List<Categoria>)request.getAttribute("categorias")){ if(c.id()==p.categoria()){ %><p><strong>Categoria:</strong> <%=Html.esc(c.nome())%></p><% }} %>
<img class="grande" src="<%=Html.link(ctx,p.capa())%>" alt="<%=Html.esc(p.titulo())%>">
<div class="galeria"><% for(Imagem i:(List<Imagem>)request.getAttribute("imagens")){ %><img src="<%=Html.link(ctx,i.caminho())%>" alt="<%=Html.esc(i.legenda())%>"><% } %></div>
<p><%=Html.esc(p.resumo())%></p><p><%=Html.esc(p.descricao())%></p>
<h3>Finalidade</h3><p><%=Html.esc(p.finalidade())%></p>
<h3>Aplicação prática</h3><p><%=Html.esc(p.aplicacao())%></p>
<% if("PAGO".equals(p.tipo())){ %>
 <h2><%=Html.preco(p.preco())%></h2>
 <% if(request.getParameter("ok")!=null){ %><p class="aviso">Solicitação enviada com sucesso!</p><% } %>
 <form class="campos" method="post" action="<%=ctx%>/solicitacoes-compra">
 <input type="hidden" name="csrf" value="<%=csrf%>"><input type="hidden" name="id_projeto" value="<%=p.id()%>">
 <label>Nome<input name="nome" maxlength="120" required></label><label>E-mail<input type="email" name="email" maxlength="180" required></label>
 <label>Telefone<input name="telefone" maxlength="30"></label><label>Mensagem<textarea name="mensagem" maxlength="5000"></textarea></label>
 <button class="botao">Solicitar informações</button></form>
<% } else if(p.download()!=null){ %><a class="botao" href="<%=Html.link(ctx,p.download())%>" download>Download gratuito</a><% } %>
<p><a href="<%=ctx%>/projetos">Voltar ao catálogo</a></p>
</section>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
