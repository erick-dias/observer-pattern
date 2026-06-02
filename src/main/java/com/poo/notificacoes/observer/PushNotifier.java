package com.poo.notificacoes.observer;

import com.poo.notificacoes.annotation.Notificador;

@Notificador(tipo = "push")
public class PushNotifier implements Observer {

    @Override
    public void update(String mensagem) {
        System.out.println("[Push] " + mensagem);
    }
}
