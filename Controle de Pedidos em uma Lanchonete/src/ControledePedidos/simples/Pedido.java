package ControledePedidos.simples;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    public List<Produto> itens = new ArrayList<>();
    public double valorTotal = 0;

    public void adicionarProduto(Produto p) {
        if (p != null) {
            itens.add(p);
            valorTotal += p.preco;
        }
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }
}