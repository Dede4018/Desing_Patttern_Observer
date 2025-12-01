package org.example;

public class Cliente implements Observer {

    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(String mensagem) {
        System.out.println("Cliente " + nome + " recebeu a notificação: " + mensagem);
    }
}
