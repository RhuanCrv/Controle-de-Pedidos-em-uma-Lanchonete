package ControledePedidos.mvc.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Produto> itens = new ArrayList<>();
    private double valorTotal = 0;

    public void adicionarProduto(Produto p) {
        this.itens.add(p);
        this.valorTotal += p.getPreco();
    }

    public List<Produto> getItens() {
        return itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}