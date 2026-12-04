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
<section class="caixa larga"><h1>Gerenciamento de Projetos</h1>
<% if(request.getParameter("ok")!=null){ %><p class="aviso">Alteração salva.</p><% } %>
<% if(request.getParameter("erro")!=null){ %><p class="aviso erro">Este projeto tem solicitações de compra. Desmarque "Publicado" em vez de excluir.</p><% } %>
<a class="botao laranja" href="<%=ctx%>/admin/projeto">+ Novo Projeto 3D</a>
<table><tr><th>ID</th><th>Título</th><th>Categoria</th><th>Preço</th><th>Status</th><th>Ações</th></tr>
<% Map<Integer,String> nomes=new HashMap<>(); for(Categoria c:(List<Categoria>)request.getAttribute("categorias"))nomes.put(c.id(),c.nome());
for(Projeto p:(List<Projeto>)request.getAttribute("projetos")){ %>
<tr><td><%=p.id()%></td><td><%=Html.esc(p.titulo())%></td><td><%=Html.esc(nomes.get(p.categoria()))%></td><td><%="PAGO".equals(p.tipo())?Html.preco(p.preco()):"Gratuito"%></td><td><%=p.publicado()?"Publicado":"Rascunho"%></td>
<td><a href="<%=ctx%>/admin/projeto?id=<%=p.id()%>">Editar</a>
<form method="post" action="<%=ctx%>/admin/projeto" onsubmit="return confirm('Excluir este projeto?')"><input type="hidden" name="csrf" value="<%=csrf%>"><input type="hidden" name="id" value="<%=p.id()%>"><button name="acao" value="excluir">Excluir</button></form></td></tr>
<% } %></table></section>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
