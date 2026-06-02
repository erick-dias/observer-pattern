package com.poo.notificacoes.observer;

import com.poo.notificacoes.annotation.Notificador;

@Notificador(tipo = "sms")
public class SmsNotifier implements Observer {

    @Override
    public void update(String mensagem) {
        System.out.println("[SMS] " + mensagem);
    }
}
