# Backlog do produto — Cupcake Gourmet

## Objetivo
Facilitar pedidos, pagamentos e acompanhamento de entregas da loja de cupcakes gourmet, além de apoiar a organização dos pedidos.

## Histórias de usuário
1. Como cliente, quero visualizar o catálogo para escolher os cupcakes.
2. Como cliente, quero criar meu cadastro para informar meus dados de contato e entrega.
3. Como cliente, quero adicionar produtos ao carrinho para montar meu pedido.
4. Como cliente, quero selecionar uma forma de pagamento e confirmar o pedido.
5. Como cliente, quero acompanhar o status para saber como está a entrega.
6. Como funcionário, quero visualizar os pedidos recebidos para organizar a produção.
7. Como funcionário, quero atualizar o status para informar o andamento do pedido.

## Priorização
- **Alta:** catálogo, cadastro, carrinho, criação do pedido e acompanhamento.
- **Média:** painel de gestão e atualização de status.
- **Futura:** integração com gateway de pagamento real, autenticação e notificações.

## Critérios de aceite
- Produtos ativos aparecem no catálogo com descrição e preço.
- O cliente consegue cadastrar e usar o e-mail cadastrado para concluir o pedido.
- O carrinho permite adicionar e remover produtos.
- O pedido é persistido no MySQL com itens, total, forma de pagamento e status.
- A tela de acompanhamento mostra o status salvo no banco.
