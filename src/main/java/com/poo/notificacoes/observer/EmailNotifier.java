package com.poo.notificacoes.observer;

public class EmailNotifier implements Observer {

    @Override
    public void update(String mensagem) {
        System.out.println("[Email] " + mensagem);
    }
}
