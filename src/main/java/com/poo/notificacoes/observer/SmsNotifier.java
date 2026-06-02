package com.poo.notificacoes.observer;


public class SmsNotifier implements Observer {
    @Override
    public void update(String mensagem) {
        System.out.println("[SMS] " + mensagem);
    }
}
