# Modelagem UML

## Diagrama de casos de uso
```mermaid
flowchart LR
  C[Cliente] --> U1((Visualizar catálogo))
  C --> U2((Cadastrar-se))
  C --> U3((Montar carrinho))
  C --> U4((Finalizar pedido))
  C --> U5((Acompanhar pedido))
  F[Funcionário] --> U6((Consultar pedidos))
  F --> U7((Atualizar status))
```

## Diagrama de classes
```mermaid
classDiagram
  class Cliente {+Long id +String nome +String email +String telefone +String endereco}
  class Produto {+Long id +String nome +String descricao +BigDecimal preco +String sabor +boolean ativo}
  class Pedido {+Long id +LocalDateTime dataCriacao +String status +String formaPagamento +BigDecimal total}
  class ItemPedido {+Long id +int quantidade +BigDecimal precoUnitario +BigDecimal getSubtotal()}
  Cliente "1" --> "0..*" Pedido
  Pedido "1" *-- "1..*" ItemPedido
  Produto "1" --> "0..*" ItemPedido
```
