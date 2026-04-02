package classes;

import interfaces.entityInterfaces;

public class Pessoa implements entityInterfaces {
    String nome;

    public Pessoa (String nome) {
        this.nome = nome;
    }

    @Override
    public void save() {
        System.out.println("salvando a pessoa");
    }
}


