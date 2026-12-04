SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS printverse CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE printverse;
CREATE TABLE IF NOT EXISTS administrador (
 id_administrador INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL,
 email VARCHAR(180) NOT NULL UNIQUE, senha_hash VARCHAR(255) NOT NULL,
 ativo BOOLEAN NOT NULL DEFAULT TRUE, data_criacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS categoria (
 id_categoria INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(100) NOT NULL UNIQUE,
 descricao VARCHAR(255)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS projeto (
 id_projeto INT AUTO_INCREMENT PRIMARY KEY, id_categoria INT NOT NULL, id_administrador INT NOT NULL,
 titulo VARCHAR(160) NOT NULL, descricao_curta VARCHAR(255) NOT NULL, descricao_completa TEXT,
 finalidade TEXT, aplicacao_pratica TEXT, tipo_acesso ENUM('GRATUITO','PAGO') NOT NULL DEFAULT 'GRATUITO',
 preco DECIMAL(10,2) NULL, arquivo_download VARCHAR(500), imagem_capa VARCHAR(500),
 destaque BOOLEAN NOT NULL DEFAULT FALSE, publicado BOOLEAN NOT NULL DEFAULT FALSE,
 data_criacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 data_atualizacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
 FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria),
 FOREIGN KEY (id_administrador) REFERENCES administrador(id_administrador),
 CHECK ((tipo_acesso='GRATUITO' AND (preco IS NULL OR preco=0)) OR (tipo_acesso='PAGO' AND preco>0))
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS contato_mensagem (
 id_mensagem INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL,
 email VARCHAR(180) NOT NULL, assunto VARCHAR(160) NOT NULL, mensagem TEXT NOT NULL,
 lida BOOLEAN NOT NULL DEFAULT FALSE, data_envio DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS imagem_projeto (
 id_imagem INT AUTO_INCREMENT PRIMARY KEY, id_projeto INT NOT NULL,
 caminho_imagem VARCHAR(500) NOT NULL, legenda VARCHAR(255), ordem INT NOT NULL DEFAULT 1,
 FOREIGN KEY (id_projeto) REFERENCES projeto(id_projeto) ON DELETE CASCADE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS solicitacao_compra (
 id_solicitacao INT AUTO_INCREMENT PRIMARY KEY, id_projeto INT NOT NULL,
 nome VARCHAR(120) NOT NULL, email VARCHAR(180) NOT NULL, telefone VARCHAR(30),
 mensagem TEXT, status ENUM('NOVA','RESPONDIDA','CONCLUIDA') NOT NULL DEFAULT 'NOVA',
 data_solicitacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY (id_projeto) REFERENCES projeto(id_projeto)
) ENGINE=InnoDB;
INSERT IGNORE INTO categoria(nome,descricao) VALUES
('Estudantes','Projetos para estudantes'),('Organização','Objetos para organização'),
('Ergonomia','Projetos de ergonomia'),('Sustentabilidade','Reaproveitamento de materiais');