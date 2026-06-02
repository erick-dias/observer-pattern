package com.poo.notificacoes.service;

import java.util.ArrayList;
import java.util.List;

import com.poo.notificacoes.observer.Observer;

/*
 * Serviço responsável por cadastrar promoções.
 *
 * Esta é a VERSÃO REFATORADA com o padrão Observer!
 *
 * No padrão Observer, esta classe assume o papel de SUBJECT —
 * ela mantém uma lista de observadores e os notifica
 * automaticamente quando algo muda (no caso, quando uma
 * nova promoção é cadastrada).
 *
 * COMPARE com a versão anterior:
 *
 *   ANTES (sem padrão):
 *     - A classe conhecia diretamente Email, SMS e Push.
 *     - Cada novo canal exigia alterar essa classe.
 *
 *   AGORA (com Observer):
 *     - A classe conhece apenas a interface Observer.
 *     - Novos canais podem ser adicionados sem alterar
 *       uma única linha deste arquivo.
 *
 * Esse é o desacoplamento que o padrão Observer entrega.
 */

public class PromocaoService {

    /*
     * Lista interna de observadores que serão notificados
     * sempre que uma nova promoção for cadastrada.
     *
     * Repare que o tipo é Observer (a interface) — não
     * EmailNotifier, SmsNotifier ou PushNotifier.
     * O serviço NÃO conhece as implementações concretas.
     */
    private final List<Observer> observers = new ArrayList<>();

    /*
     * Adiciona um novo observador na lista.
     *
     * É por aqui que o ObserverLoader vai registrar os
     * notificadores descobertos via Reflection.
     */
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    /*
     * Percorre a lista de observadores e chama update() em
     * cada um, repassando a mensagem da promoção.
     */
    public void notifyObservers(String mensagem) {
        for (Observer observer : observers) {
            observer.update(mensagem);
        }
    }

    /*
     * Método de negócio — cadastra uma nova promoção e
     * dispara as notificações.
     *
     * Repare como ficou simples: registra a promoção e
     * delega o resto para notifyObservers().
     */
    public void novaPromocao(String mensagem) {
        System.out.println(">> Nova promoção cadastrada: " + mensagem);
        notifyObservers(mensagem);
    }
}
