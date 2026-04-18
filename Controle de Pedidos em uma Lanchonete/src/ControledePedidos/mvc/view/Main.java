package ControledePedidos.mvc.view;

import ControledePedidos.mvc.controller.LanchoneteController;
import ControledePedidos.mvc.model.Pedido;
import ControledePedidos.mvc.model.Produto;

import java.util.Scanner;

public class Main {
    private static Scanner leitor = new Scanner(System.in);
    private static LanchoneteController controller = new LanchoneteController();

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\nLanchonete Don Carvalho");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Registrar Pedido (Venda)");
            System.out.println("3. Consultar Faturamento");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(leitor.nextLine());
                switch (opcao) {
                    case 1 -> telaCadastro();
                    case 2 -> telaVenda();
                    case 3 -> telaRelatorio();
                }
            } catch (Exception e) {
                System.out.println("Erro: Opção inválida.");
            }
        }
    }

    private static void telaCadastro() {
        System.out.println("\n--Novo Produto--");
        String nome = lerTexto("Nome: ");
        String desc = lerTexto("Descrição: ");
        double preco = lerValor("Preço: R$ ");

        controller.cadastrarNoCardapio(new Produto(nome, desc, preco));
        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void telaVenda() {
        if (controller.getCardapio().isEmpty()) {
            System.out.println("Erro: Não existem produtos cadastrados no cardápio!");
            return;
        }

        Pedido novoPedido = new Pedido();
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n--Produtos disponiveis--");
            for (Produto p : controller.getCardapio()) {
                System.out.println("- " + p.getNome() + " (R$ " + p.getPreco() + ")");
            }

            String busca = lerTexto("Qual produto o cliente deseja? ");
            Produto p = controller.buscarProdutoNoCardapio(busca);

            if (p != null) {
                novoPedido.adicionarProduto(p);
                System.out.println(">> " + p.getNome() + " adicionado!");
            } else {
                System.out.println("Erro: Esse produto não existe no cardápio!");
            }

            System.out.print("Deseja adicionar mais um item? (s/n): ");
            continuar = leitor.nextLine();
        }

        if (novoPedido.getItens().isEmpty()) {
            System.out.println("Venda cancelada: Pedido vazio.");
        } else {
            controller.registrarVendaFinalizada(novoPedido);
            System.out.println("Venda encerrada! Total: R$ " + novoPedido.getValorTotal());
        }
    }

    private static void telaRelatorio() {
        System.out.println("\n--Resumo Financeiro--");
        System.out.println("Total de vendas hoje: " + controller.totalDeVendas());
        System.out.println("Faturamento Bruto: R$ " + controller.obterFaturamentoTotal());
    }

    private static String lerTexto(String msg) {
        String t = "";
        while (t.trim().isEmpty()) {
            System.out.print(msg);
            t = leitor.nextLine();
            if (t.trim().isEmpty()) System.out.println("Erro: Campo obrigatório.");
        }
        return t;
    }

    private static double lerValor(String msg) {
        double v = -1;
        while (v < 0) {
            System.out.print(msg);
            try {
                v = Double.parseDouble(leitor.nextLine());
                if (v < 0) System.out.println("Erro: O valor deve ser maior ou igual a zero.");
            } catch (Exception e) {
                System.out.println("Erro: Digite um número válido.");
            }
        }
        return v;
    }
}