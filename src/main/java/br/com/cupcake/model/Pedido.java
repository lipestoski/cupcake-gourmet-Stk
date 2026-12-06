package br.com.cupcake.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name="pedidos")
public class Pedido {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Cliente cliente;
    private LocalDateTime dataCriacao = LocalDateTime.now();
    private String status = "RECEBIDO";
    private String formaPagamento;
    private String statusPagamento = "PENDENTE";
    private BigDecimal total = BigDecimal.ZERO;
    @OneToMany(mappedBy="pedido", cascade=CascadeType.ALL, orphanRemoval=true) private List<ItemPedido> itens = new ArrayList<>();

    protected Pedido() {}
    public Pedido(Cliente cliente,String formaPagamento){this.cliente=cliente;this.formaPagamento=formaPagamento;}
    public void adicionarItem(Produto produto,int quantidade){
        ItemPedido item=new ItemPedido(this,produto,quantidade,produto.getPreco());
        itens.add(item); total=total.add(item.getSubtotal());
    }
    public Long getId(){return id;} public Cliente getCliente(){return cliente;}
    public LocalDateTime getDataCriacao(){return dataCriacao;} public String getStatus(){return status;}
    public String getFormaPagamento(){return formaPagamento;} public String getStatusPagamento(){return statusPagamento;}
    public BigDecimal getTotal(){return total;} public List<ItemPedido> getItens(){return itens;}
    public void setStatus(String v){status=v;} public void setStatusPagamento(String v){statusPagamento=v;}
}
