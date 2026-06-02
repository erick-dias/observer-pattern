package com.poo.notificacoes.observer;

import com.poo.notificacoes.annotation.Notificador;


@Notificador(tipo = "email")
public class EmailNotifier implements Observer {

    @Override
    public void update(String mensagem) {
        System.out.println("[Email] " + mensagem);
    }
}
