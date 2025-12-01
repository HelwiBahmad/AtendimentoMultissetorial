package br.model;

import java.util.PriorityQueue;

public class SetorPrioridade extends Setor {

    private PriorityQueue<Usuario> filaPrioridade =
            new PriorityQueue<>((a, b) -> Integer.compare(a.getPrioridade(), b.getPrioridade()));

    public SetorPrioridade(String nome) {
        super(nome);
    }

    @Override
    public void adicionar(Usuario u) {
        filaPrioridade.offer(u);
    }

    @Override
    public Usuario atender() {
        return filaPrioridade.poll();
    }

    @Override
    public void mostrar() {
        System.out.println(nome + " (Prioridade): " + filaPrioridade);
    }
}
