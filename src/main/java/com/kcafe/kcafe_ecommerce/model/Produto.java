package com.kcafe.kcafe_ecommerce.model;
import jakarta.persistence.*;

// É A PRÓPRIA ENTIDADE QUE VAI NO BANCO DE DADOS

@Entity
@Table(name = "produtos_catalogo")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    
    private String nome;
    private Double preco;
    private String descricao;
    private Integer quantidade;

    
    
    public Produto() {
    }

    public Produto(Long id, String nome, Double preco, String descricao, Integer quantidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
    
    

}
