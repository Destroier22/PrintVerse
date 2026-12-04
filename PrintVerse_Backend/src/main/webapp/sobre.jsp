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
<section class="banner"><h1>Sobre Nós</h1></section>
<section class="caixa"><h2>Nossa História</h2>
<p>O PrintVerse nasceu como um projeto de extensão universitária no Centro Universitário ENIAC, com a missão de aproximar a impressão 3D das necessidades reais de estudantes, educadores e entusiastas da tecnologia.</p>
<p>Encontrar modelos para organização, ergonomia e reaproveitamento de materiais exigia buscas dispersas. Por isso criamos um catálogo centralizado, que distingue opções gratuitas e pagas.</p>
<h2>Equipe</h2><ul><li>Bruna Viana Cunha</li><li>João Paulo Pires Alves dos Santos</li><li>Lucas Camillo Carlos</li></ul>
<a class="botao" href="<%=ctx%>/projetos">Conheça nosso catálogo</a></section>
</main>
<footer><p>Entre em <a href="<%=ctx%>/contato">contato</a> para mais informações!</p><small>PrintVerse • Projeto de Extensão Web Standard</small></footer>
</body></html>
