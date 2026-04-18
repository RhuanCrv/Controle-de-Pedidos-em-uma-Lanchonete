package ControledePedidos.simples;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner leitor = new Scanner(System.in);
    private static List<Produto> cardapio = new ArrayList<>();
    private static List<Pedido> vendasDoDia = new ArrayList<>();

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nLanchonete Don Carvalho");
            System.out.println("1. Cadastrar Produto no Cardápio");
            System.out.println("2. Registrar Novo Pedido (Venda)");
            System.out.println("3. Relatório de Faturamento do Dia");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(leitor.nextLine());
                if (opcao == 1) cadastrarProduto();
                else if (opcao == 2) realizarVenda();
                else if (opcao == 3) exibirFaturamento();
            } catch (Exception e) {
                System.out.println("Erro: Opção inválida!");
            }
        }
    }

    private static void cadastrarProduto() {
        System.out.println("\n--Cadastrar Produto--");
        String nome = lerTexto("Nome do Produto: ");
        String desc = lerTexto("Descrição: ");
        double preco = lerValor("Preço de Venda: R$ ");

        cardapio.add(new Produto(nome, desc, preco));
        System.out.println("Sucesso: Produto adicionado ao cardápio!");
    }

    private static void realizarVenda() {
        if (cardapio.isEmpty()) {
            System.out.println("Erro: Você precisa cadastrar produtos no cardápio antes de vender!");
            return;
        }

        Pedido novoPedido = new Pedido();
        boolean adicionando = true;

        while (adicionando) {
            System.out.println("\n--Itens no Cardapio--");
            for (int i = 0; i < cardapio.size(); i++) {
                System.out.println((i + 1) + ". " + cardapio.get(i).nome + " - R$ " + cardapio.get(i).preco);
            }

            System.out.print("Digite o nome do produto para adicionar (ou 'fim' para fechar): ");
            String busca = leitor.nextLine();

            if (busca.equalsIgnoreCase("fim")) {
                adicionando = false;
            } else {
                Produto encontrado = null;
                for (Produto p : cardapio) {
                    if (p.nome.equalsIgnoreCase(busca)) {
                        encontrado = p;
                        break;
                    }
                }

                if (encontrado != null) {
                    novoPedido.adicionarProduto(encontrado);
                    System.out.println(">> " + encontrado.nome + " adicionado!");
                } else {
                    System.out.println("Erro: Produto não encontrado no cardápio!");
                }
            }
        }

        if (novoPedido.itens.isEmpty()) {
            System.out.println("Venda cancelada: Nenhum produto foi adicionado.");
        } else {
            vendasDoDia.add(novoPedido);
            System.out.println("\nVenda finalizada!");
            System.out.println("Total da Conta: R$ " + novoPedido.valorTotal);
        }
    }

    private static void exibirFaturamento() {
        System.out.println("\n--Consulta de Vendas--");
        double faturamentoTotal = 0;
        for (Pedido p : vendasDoDia) {
            faturamentoTotal += p.valorTotal;
        }
        System.out.println("Total de pedidos realizados: " + vendasDoDia.size());
        System.out.println("Faturamento total do período: R$ " + faturamentoTotal);
    }

    private static String lerTexto(String msg) {
        String t = "";
        while (t.trim().isEmpty()) {
            System.out.print(msg);
            t = leitor.nextLine();
            if (t.trim().isEmpty()) System.out.println("Erro: Preenchimento obrigatório!");
        }
        return t;
    }

    private static double lerValor(String msg) {
        double v = -1;
        while (v < 0) {
            System.out.print(msg);
            try {
                v = Double.parseDouble(leitor.nextLine());
                if (v < 0) System.out.println("Erro: O valor deve ser positivo!");
            } catch (Exception e) {
                System.out.println("Erro: Digite um número válido.");
            }
        }
        return v;
    }
}