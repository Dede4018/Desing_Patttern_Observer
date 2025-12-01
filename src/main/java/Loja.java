package org.example;

import java.util.ArrayList;
import java.util.List;

public class Loja implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private String promocao;

    @Override
    public void adicionarObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removerObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notificarObservers() {
        for (Observer o : observers) {
            o.update(promocao);
        }
    }

    public void lancarPromocao(String novaPromocao) {
        this.promocao = novaPromocao;
        System.out.println("Loja lançou uma promoção: " + novaPromocao);
        notificarObservers();
    }
}
