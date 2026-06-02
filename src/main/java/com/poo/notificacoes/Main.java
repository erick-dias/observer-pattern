package com.poo.notificacoes;

public class Main {

    public static void main(String[] args) {

        PromocaoService servico = new PromocaoService();
        System.out.println("=== Sistema de Notificações de Promoções ===");
        System.out.println();
        servico.novaPromocao("50% OFF em todos os produtos!");
        System.out.println();
        servico.novaPromocao("Frete grátis em compras acima de R$ 99,00");
    }
}
