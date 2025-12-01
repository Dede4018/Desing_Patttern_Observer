package org.example;

public class Main {
    public static void main(String[] args) {

        Loja loja = new Loja();

        Cliente c1 = new Cliente("Ademar");
        Cliente c2 = new Cliente("João");
        Cliente c3 = new Cliente("Maria");

        // Inscrevendo clientes
        loja.adicionarObserver(c1);
        loja.adicionarObserver(c2);
        loja.adicionarObserver(c3);

        // Nova promoção
        loja.lancarPromocao("Promoção de 50% OFF em todos os produtos!");

        // Removendo um cliente
        loja.removerObserver(c2);

        // Nova promoção
        loja.lancarPromocao("Compre 1 e leve 2!");
    }
}
