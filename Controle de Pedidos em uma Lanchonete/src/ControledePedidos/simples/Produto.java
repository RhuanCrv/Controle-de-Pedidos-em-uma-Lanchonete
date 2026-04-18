package ControledePedidos.simples;

public class Produto {
    public String nome;
    public String descricao;
    public double preco;

    public Produto(String nome, String descricao, double preco) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O nome do produto não pode ser vazio!");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Erro: O preço não pode ser negativo!");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }
}
