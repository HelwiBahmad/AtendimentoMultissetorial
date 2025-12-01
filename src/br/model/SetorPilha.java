package br.model;

import java.util.ArrayDeque;
import java.util.Deque;

public class SetorPilha extends Setor {

    private Deque<Usuario> pilha = new ArrayDeque<>();

    public SetorPilha(String nome) {
        super(nome);
    }

    @Override
    public void adicionar(Usuario u) {
        pilha.push(u);
    }

    @Override
    public Usuario atender() {
        return pilha.poll();
    }

    @Override
    public void mostrar() {
        System.out.println(nome + " (LIFO): " + pilha);
    }
}

