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
<% Projeto p=(Projeto)request.getAttribute("projeto"); boolean novo=p==null;
StringBuilder extras=new StringBuilder(); if(!novo)for(Imagem i:(List<Imagem>)request.getAttribute("imagens"))extras.append(i.caminho()).append('\n'); %>
<section class="caixa"><h1><%=novo?"Novo projeto":"Editar projeto"%></h1>
<form class="campos" method="post" action="<%=ctx%>/admin/projeto"><input type="hidden" name="csrf" value="<%=csrf%>"><input type="hidden" name="id" value="<%=novo?"":String.valueOf(p.id())%>">
<label>Título<input name="titulo" maxlength="160" required value="<%=novo?"":Html.esc(p.titulo())%>"></label>
<label>Categoria<select name="categoria"><% for(Categoria c:(List<Categoria>)request.getAttribute("categorias")){ %><option value="<%=c.id()%>" <%=!novo&&c.id()==p.categoria()?"selected":""%>><%=Html.esc(c.nome())%></option><% } %></select></label>
<label>Descrição curta<input name="resumo" maxlength="255" required value="<%=novo?"":Html.esc(p.resumo())%>"></label>
<label>Descrição completa<textarea name="descricao"><%=novo?"":Html.esc(p.descricao())%></textarea></label>
<label>Finalidade<textarea name="finalidade"><%=novo?"":Html.esc(p.finalidade())%></textarea></label>
<label>Aplicação prática<textarea name="aplicacao"><%=novo?"":Html.esc(p.aplicacao())%></textarea></label>
<label>Tipo de acesso<select name="tipo"><option value="GRATUITO">Gratuito</option><option value="PAGO" <%=!novo&&"PAGO".equals(p.tipo())?"selected":""%>>Pago</option></select></label>
<label>Preço (somente pagos)<input name="preco" type="number" step="0.01" min="0.01" value="<%=novo||p.preco()==null?"":p.preco().toPlainString()%>"></label>
<label>Arquivo para download (somente gratuitos, ex.: arquivos/cubo.stl)<input name="download" maxlength="500" value="<%=novo?"":Html.esc(p.download())%>"></label>
<label>Imagem de capa (ex.: img/foto.jpg ou https://...)<input name="capa" maxlength="500" value="<%=novo?"":Html.esc(p.capa())%>"></label>
<label>Outras imagens (uma por linha)<textarea name="imagens"><%=Html.esc(extras)%></textarea></label>
<label class="linha"><input type="checkbox" name="destaque" <%=!novo&&p.destaque()?"checked":""%>> Destaque na Home</label>
<label class="linha"><input type="checkbox" name="publicado" <%=!novo&&p.publicado()?"checked":""%>> Publicado</label>
<button class="botao">Salvar</button></form></section>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
