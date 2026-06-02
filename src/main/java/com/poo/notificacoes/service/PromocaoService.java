package com.poo.notificacoes.service;

import java.util.ArrayList;
import java.util.List;

import com.poo.notificacoes.observer.Observer;

public class PromocaoService {
    private final List<Observer> observers = new ArrayList<>();
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    public void notifyObservers(String mensagem) {
        for (Observer observer : observers) {
            observer.update(mensagem);
        }
    }
    public void novaPromocao(String mensagem) {
        System.out.println(">> Nova promoção cadastrada: " + mensagem);
        notifyObservers(mensagem);
    }
}