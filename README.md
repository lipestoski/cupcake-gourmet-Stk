# Cupcake Gourmet — Projeto de Intervenção

Aplicação web acadêmica para uma loja de cupcakes gourmet. O projeto segue as tecnologias descritas no PIT: **Java** como linguagem principal e **MySQL** para armazenamento, além de backlog, histórias de usuário e modelagem UML.

## Funcionalidades implementadas
- Catálogo de cupcakes com dados iniciais de demonstração.
- Cadastro de clientes.
- Carrinho com inclusão e remoção de produtos.
- Finalização do pedido com seleção de forma de pagamento.
- Registro de pedidos e itens no MySQL.
- Acompanhamento do status do pedido.
- Painel demonstrativo para funcionários consultarem e atualizarem pedidos.

## Tecnologias
- Java 21
- Spring Boot 3.4
- Spring MVC + Thymeleaf
- Spring Data JPA / Hibernate
- MySQL 8.4
- Maven
- HTML e CSS

## Como executar localmente
1. Instale Java 21, Maven e Docker.
2. Na pasta do projeto, inicie o banco:
   ```bash
   docker compose up -d
   ```
3. Execute a aplicação:
   ```bash
   mvn spring-boot:run
   ```
4. Acesse `http://localhost:8080`.

O banco padrão criado pelo Docker é `cupcake_db`, usuário `cupcake` e senha `cupcake123`. Para outro ambiente, configure `DB_URL`, `DB_USER` e `DB_PASSWORD`.

## Fluxo para demonstração
1. Abra a página inicial e mostre os produtos.
2. Cadastre um cliente em `/cadastro`.
3. Adicione cupcakes ao carrinho e abra `/carrinho`.
4. Finalize usando o e-mail cadastrado e escolha uma forma de pagamento.
5. Mostre a tela de acompanhamento do pedido.
6. Abra `/admin/pedidos` e altere o status para `EM_PREPARO`, `SAIU_PARA_ENTREGA` e `ENTREGUE`.

## Atenção: pagamento e segurança
Este é um protótipo acadêmico. As opções PIX e cartão são **apenas registros demonstrativos**: nenhuma cobrança real é realizada. Para pagamentos reais, é necessário integrar um gateway (por exemplo, Mercado Pago ou outro provedor), configurar credenciais e validar webhooks. O painel `/admin/pedidos` está aberto para demonstração e deve receber autenticação/autorização antes de qualquer uso real. Não utilizar dados reais ou sensíveis neste protótipo.

## Estrutura
- `src/main/java`: entidades, repositórios, controlador e inicialização.
- `src/main/resources/templates`: páginas HTML Thymeleaf.
- `src/main/resources/static`: estilos CSS.
- `docs/BACKLOG.md`: backlog e histórias de usuário.
- `docs/MODELAGEM-UML.md`: diagramas UML.

## Repositório GitHub
Crie um repositório vazio no GitHub e execute:
```bash
git init
git add .
git commit -m "Projeto inicial Cupcake Gourmet"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/cupcake-gourmet.git
git push -u origin main
```
Substitua `SEU-USUARIO` pelo seu usuário do GitHub.

## Hospedagem
A aplicação requer Java 21 e conexão com MySQL. Para publicar, use um serviço que aceite aplicações Java e um banco MySQL gerenciado. Configure as variáveis `DB_URL`, `DB_USER`, `DB_PASSWORD` e `PORT`. O endereço público só existirá depois de criar a conta/serviço e concluir o deploy.

## Escopo e limitações desta versão
- Cadastro simples sem senha/autenticação.
- Carrinho mantido na sessão do navegador.
- Pagamento simulado, sem transação financeira.
- Painel administrativo demonstrativo, sem controle de acesso.
- Não há integração com transportadora nem notificações automáticas.

## Publicação na internet
Este pacote inclui um `Dockerfile` para facilitar a publicação na Railway com Java 21. Para o banco de dados, crie um serviço MySQL na mesma aplicação e configure `DB_URL`, `DB_USER` e `DB_PASSWORD` usando as variáveis do serviço MySQL. Consulte `HOSPEDAGEM-PASSO-A-PASSO.txt` para o roteiro iniciante, incluindo GitHub e geração do endereço público.
