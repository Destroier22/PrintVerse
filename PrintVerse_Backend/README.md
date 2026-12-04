# PrintVerse

Catálogo de projetos de impressão 3D. Java 17, JSP/Servlet, Maven, Tomcat 10.1 e MariaDB.

## Como rodar
1. Importe `database/printverse.sql` no MariaDB.
2. Defina as variáveis `PRINTVERSE_DB_USER` e `PRINTVERSE_DB_PASSWORD` (e `PRINTVERSE_DB_URL`, se o banco não for o local).
3. Crie o administrador:

       mvn compile dependency:copy-dependencies
       java -cp "target/classes;target/dependency/*" br.com.printverse.util.CriarAdmin

   No Linux ou macOS, troque `;` por `:`.
4. Importe `database/dados_demo.sql` (opcional, 6 projetos de exemplo).
5. Execute `mvn clean package`, copie `target/printverse.war` para `webapps` do Tomcat e abra http://localhost:8080/printverse/

## Páginas
Início, Catálogo, Detalhes (download ou solicitação de compra), Sobre Nós, Contato, Login e Painel administrativo (projetos, mensagens e solicitações).

## Imagens e arquivos
O painel recebe caminhos, não faz upload. Coloque os arquivos em `src/main/webapp/img` ou `src/main/webapp/arquivos` e gere o WAR novamente.
O arquivo `cubo-demonstracao.stl` é só um exemplo: troque pelos modelos reais.

## Enviar ao Git
Crie um repositório vazio no GitHub e, na pasta do projeto:

    git init
    git add .
    git commit -m "PrintVerse"
    git branch -M main
    git remote add origin URL_DO_REPOSITORIO
    git push -u origin main

## Limitações
Sem limite de tentativas de login, sem upload de arquivos e sem pagamento (fora do escopo).
