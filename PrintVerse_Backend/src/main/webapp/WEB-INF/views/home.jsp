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
<section class="banner"><h1>Transformando filamento em soluções práticas e sustentáveis</h1><p>Projetos de impressão 3D gratuitos e sob encomenda para estudos, organização e ergonomia.</p></section>
<section class="caixa centro"><h2>Quem somos?</h2><p>O PrintVerse reúne em um único catálogo projetos voltados a estudantes, organização, ergonomia e sustentabilidade.</p><a class="botao" href="<%=ctx%>/sobre.jsp">Saiba Mais</a></section>
<h2 class="centro">Conheça nossos projetos!</h2>
<div class="grade">
<% for(Projeto p:(List<Projeto>)request.getAttribute("projetos")){ %>
 <article class="card"><img src="<%=Html.link(ctx,p.capa())%>" alt="<%=Html.esc(p.titulo())%>">
 <span class="selo <%="PAGO".equals(p.tipo())?"pago":""%>"><%="PAGO".equals(p.tipo())?Html.preco(p.preco()):"GRATUITO"%></span>
 <h3><%=Html.esc(p.titulo())%></h3><p><%=Html.esc(p.resumo())%></p>
 <a class="botao claro" href="<%=ctx%>/projetos?id=<%=p.id()%>">Saiba Mais</a></article>
<% } %>
</div>
<% if(((List<?>)request.getAttribute("projetos")).isEmpty()){ %><p class="centro">Nenhum projeto encontrado.</p><% } %>
<p class="centro"><a class="botao laranja" href="<%=ctx%>/projetos">Ver Catálogo Completo</a></p>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
