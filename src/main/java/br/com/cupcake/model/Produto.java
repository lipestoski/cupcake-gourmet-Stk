package br.com.cupcake.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Produto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String nome;
    @Column(length=1000) private String descricao;
    @NotNull @DecimalMin("0.01") private BigDecimal preco;
    private String sabor;
    private boolean ativo = true;

    protected Produto() {}
    public Produto(String nome, String descricao, BigDecimal preco, String sabor, boolean ativo) {
        this.nome=nome; this.descricao=descricao; this.preco=preco; this.sabor=sabor; this.ativo=ativo;
    }
    public Long getId(){return id;} public String getNome(){return nome;}
    public String getDescricao(){return descricao;} public BigDecimal getPreco(){return preco;}
    public String getSabor(){return sabor;} public boolean isAtivo(){return ativo;}
    public void setNome(String v){nome=v;} public void setDescricao(String v){descricao=v;}
    public void setPreco(BigDecimal v){preco=v;} public void setSabor(String v){sabor=v;}
    public void setAtivo(boolean v){ativo=v;}
}
