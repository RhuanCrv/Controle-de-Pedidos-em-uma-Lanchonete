package ControledePedidos.mvc.controller;

import ControledePedidos.mvc.model.Pedido;
import ControledePedidos.mvc.model.Produto;

import java.util.ArrayList;
import java.util.List;

public class LanchoneteController {
    private List<Produto> cardapio = new ArrayList<>();
    private List<Pedido> historicoVendas = new ArrayList<>();

    public void cadastrarNoCardapio(Produto p) {
        cardapio.add(p);
    }

    public List<Produto> getCardapio() {
        return cardapio;
    }

    public Produto buscarProdutoNoCardapio(String nome) {
        for (Produto p : cardapio) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public void registrarVendaFinalizada(Pedido p) {
        historicoVendas.add(p);
    }

    public double obterFaturamentoTotal() {
        double total = 0;
        for (Pedido p : historicoVendas) {
            total += p.getValorTotal();
        }
        return total;
    }

    public int totalDeVendas() {
        return historicoVendas.size();
    }
}