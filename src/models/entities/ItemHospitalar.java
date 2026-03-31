package model.entities;

import model.exceptions.EstoqueException;

public class ItemHospitalar {
    private Integer id;
    private String nome;
    private Integer quantidadeEmEstoque;
    private Integer estoqueMinimo; // Novo atributo!

    public ItemHospitalar(Integer id, String nome, Integer quantidadeEmEstoque, Integer estoqueMinimo) {
        this.id = id;
        this.nome = nome;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
        this.estoqueMinimo = estoqueMinimo;
    }

    // ... getters (adicione o getEstoqueMinimo()) ...

    public String getNome() {
        return nome;
    }

    public Integer getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public Integer getEstoqueMinimo() {
        return estoqueMinimo;
    }

    // Método que verifica se o item está em estado crítico
    public boolean isCritico() {
        return this.quantidadeEmEstoque <= this.estoqueMinimo;
    }

    // ... (mantenha os métodos adicionarEstoque e retirarEstoque que fizemos antes) ...
}