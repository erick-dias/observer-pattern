package com.poo.notificacoes.observer;

public class PushNotifier implements Observer {

    @Override
    public void update(String mensagem) {
        System.out.println("[Push] " + mensagem);
    }
}
