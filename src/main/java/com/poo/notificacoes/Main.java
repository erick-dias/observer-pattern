package com.poo.notificacoes;

import com.poo.notificacoes.observer.EmailNotifier;
import com.poo.notificacoes.observer.PushNotifier;
import com.poo.notificacoes.observer.SmsNotifier;
import com.poo.notificacoes.service.PromocaoService;

public class Main {

    public static void main(String[] args) {
        PromocaoService servico = new PromocaoService();
        System.out.println("Sistema de Notificações de Promoções");
        System.out.println();
        servico.addObserver(new EmailNotifier());
        servico.addObserver(new SmsNotifier());
        servico.addObserver(new PushNotifier());
        servico.novaPromocao("50% OFF em todos os produtos!");
        System.out.println();
        servico.novaPromocao("Frete grátis em compras acima de R$ 99,00");
    }
}