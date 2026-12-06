package br.com.cupcake.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Cliente {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String nome;
    @Email @NotBlank @Column(unique=true) private String email;
    @NotBlank private String telefone;
    @NotBlank private String endereco;

    protected Cliente() {}
    public Cliente(String nome,String email,String telefone,String endereco){this.nome=nome;this.email=email;this.telefone=telefone;this.endereco=endereco;}
    public Long getId(){return id;} public String getNome(){return nome;} public String getEmail(){return email;}
    public String getTelefone(){return telefone;} public String getEndereco(){return endereco;}
}
