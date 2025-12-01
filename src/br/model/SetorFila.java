package br.model;

import java.util.LinkedList;
import java.util.Queue;

public class SetorFila extends Setor {

    private Queue<Usuario> fila = new LinkedList<>();

    public SetorFila(String nome) {
        super(nome);
    }

    @Override
    public void adicionar(Usuario u) {
        fila.offer(u);
    }

    @Override
    public Usuario atender() {
        return fila.poll();
    }

    @Override
    public void mostrar() {
        System.out.println(nome + " (FIFO): " + fila);
    }
}

