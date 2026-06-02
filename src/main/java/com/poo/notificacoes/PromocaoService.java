package com.poo.notificacoes;


public class PromocaoService {

    public void novaPromocao(String mensagem) {
        System.out.println("Email: " + mensagem);
        System.out.println("SMS:   " + mensagem);
        System.out.println("Push:  " + mensagem);
    }


}
