-- Dados de demonstração. Execute DEPOIS de criar o primeiro administrador.
SET NAMES utf8mb4;
USE printverse;
INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,tipo_acesso,preco,arquivo_download,destaque,publicado)
SELECT c.id_categoria,a.id_administrador,'Organizador Modular de Mesa','Projeto de demonstração do catálogo PrintVerse.','GRATUITO',NULL,'arquivos/cubo-demonstracao.stl',1,TRUE
FROM categoria c JOIN (SELECT MIN(id_administrador) id_administrador FROM administrador) a
WHERE c.nome='Organização' AND a.id_administrador IS NOT NULL AND NOT EXISTS(SELECT 1 FROM projeto WHERE titulo='Organizador Modular de Mesa');
INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,tipo_acesso,preco,arquivo_download,destaque,publicado)
SELECT c.id_categoria,a.id_administrador,'Suporte Articulado para Notebook','Projeto de demonstração do catálogo PrintVerse.','PAGO',25,NULL,1,TRUE
FROM categoria c JOIN (SELECT MIN(id_administrador) id_administrador FROM administrador) a
WHERE c.nome='Ergonomia' AND a.id_administrador IS NOT NULL AND NOT EXISTS(SELECT 1 FROM projeto WHERE titulo='Suporte Articulado para Notebook');
INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,tipo_acesso,preco,arquivo_download,destaque,publicado)
SELECT c.id_categoria,a.id_administrador,'Case para Arduino e Protoboard','Projeto de demonstração do catálogo PrintVerse.','GRATUITO',NULL,'arquivos/cubo-demonstracao.stl',1,TRUE
FROM categoria c JOIN (SELECT MIN(id_administrador) id_administrador FROM administrador) a
WHERE c.nome='Estudantes' AND a.id_administrador IS NOT NULL AND NOT EXISTS(SELECT 1 FROM projeto WHERE titulo='Case para Arduino e Protoboard');
INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,tipo_acesso,preco,arquivo_download,destaque,publicado)
SELECT c.id_categoria,a.id_administrador,'Vaso Auto-Irrigável Modular','Projeto de demonstração do catálogo PrintVerse.','GRATUITO',NULL,'arquivos/cubo-demonstracao.stl',1,TRUE
FROM categoria c JOIN (SELECT MIN(id_administrador) id_administrador FROM administrador) a
WHERE c.nome='Sustentabilidade' AND a.id_administrador IS NOT NULL AND NOT EXISTS(SELECT 1 FROM projeto WHERE titulo='Vaso Auto-Irrigável Modular');
INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,tipo_acesso,preco,arquivo_download,destaque,publicado)
SELECT c.id_categoria,a.id_administrador,'Cortador Reciclador de Garrafa PET','Projeto de demonstração do catálogo PrintVerse.','PAGO',18,NULL,1,TRUE
FROM categoria c JOIN (SELECT MIN(id_administrador) id_administrador FROM administrador) a
WHERE c.nome='Sustentabilidade' AND a.id_administrador IS NOT NULL AND NOT EXISTS(SELECT 1 FROM projeto WHERE titulo='Cortador Reciclador de Garrafa PET');
INSERT INTO projeto(id_categoria,id_administrador,titulo,descricao_curta,tipo_acesso,preco,arquivo_download,destaque,publicado)
SELECT c.id_categoria,a.id_administrador,'Apoio Ergonômico de Punho','Projeto de demonstração do catálogo PrintVerse.','GRATUITO',NULL,'arquivos/cubo-demonstracao.stl',1,TRUE
FROM categoria c JOIN (SELECT MIN(id_administrador) id_administrador FROM administrador) a
WHERE c.nome='Ergonomia' AND a.id_administrador IS NOT NULL AND NOT EXISTS(SELECT 1 FROM projeto WHERE titulo='Apoio Ergonômico de Punho');
