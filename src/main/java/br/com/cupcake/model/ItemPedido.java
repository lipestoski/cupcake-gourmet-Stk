package br.com.cupcake.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class ItemPedido {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Pedido pedido;
    @ManyToOne(optional=false) private Produto produto;
    private int quantidade;
    private BigDecimal precoUnitario;
    protected ItemPedido(){}
    public ItemPedido(Pedido pedido,Produto produto,int quantidade,BigDecimal precoUnitario){
        this.pedido=pedido;this.produto=produto;this.quantidade=quantidade;this.precoUnitario=precoUnitario;
    }
    public Long getId(){return id;} public Produto getProduto(){return produto;}
    public int getQuantidade(){return quantidade;} public BigDecimal getPrecoUnitario(){return precoUnitario;}
    public BigDecimal getSubtotal(){return precoUnitario.multiply(BigDecimal.valueOf(quantidade));}
}
