package com.poo.notificacoes;

import java.util.List;

import com.poo.notificacoes.observer.EmailNotifier;
import com.poo.notificacoes.observer.PushNotifier;
import com.poo.notificacoes.observer.SmsNotifier;
import com.poo.notificacoes.reflection.ObserverLoader;
import com.poo.notificacoes.service.PromocaoService;


public class Main {

    public static void main(String[] args) throws Exception {
        PromocaoService servico = new PromocaoService();
        System.out.println("Sistema de Notificações de Promoções");
        System.out.println();
        List<Class<?>> candidatos = List.of(
                EmailNotifier.class,
                SmsNotifier.class,
                PushNotifier.class
        );
        ObserverLoader.registrar(servico, candidatos);
        System.out.println();
        servico.novaPromocao("50% OFF em todos os produtos!");
        System.out.println();
        servico.novaPromocao("Frete grátis em compras acima de R$ 99,00");
    }
}
