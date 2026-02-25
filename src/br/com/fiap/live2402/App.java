package br.com.fiap.live2402;

import br.com.fiap.live2402.model.Pessoa;

public class App {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("");

        // Criar uma pessoa
        Pessoa p1 = new Pessoa();
        System.out.println(p1);
        p1.nome = "Ana Maria";
        p1.altura = 1.73;
        p1.peso = 63;
        p1.cpf = "123.456.789-123";
        p1.idade = 21;
        p1.exibir();

        Pessoa p2 = new Pessoa();
        System.out.println(p2);
        p2.nome = "Pedro da Silva";
        p2.altura = 1.67;
        p2.peso = 72;
        p2.cpf = "123.456.00000";
        p2.idade = 26;
        p2.exibir();

        Pessoa p3 = new Pessoa();
        p3.nome = "José Pereira";
        System.out.println(p3);
        p3.exibir();



    }

}
