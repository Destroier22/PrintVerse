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
<section class="caixa estreita"><h1>Fale Conosco</h1><p>Dúvidas, sugestões de modelos ou parcerias acadêmicas? Envie sua mensagem.</p>
<% if(request.getParameter("ok")!=null){ %><p class="aviso">Mensagem enviada com sucesso!</p><% } %>
<form class="campos" method="post" action="<%=ctx%>/contato"><input type="hidden" name="csrf" value="<%=csrf%>">
<label>Nome<input name="nome" maxlength="120" required></label><label>E-mail<input type="email" name="email" maxlength="180" required></label>
<label>Assunto<select name="assunto"><option>Dúvida sobre um projeto</option><option>Sugestão de modelo</option><option>Parceria acadêmica</option></select></label>
<label>Mensagem<textarea name="mensagem" maxlength="5000" required></textarea></label><button class="botao">Enviar Mensagem</button></form></section>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
