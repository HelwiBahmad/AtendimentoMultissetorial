package br.model;
public class Usuario {
    private final String nome;
    private final int prioridade; // usado apenas para secretaria

    public Usuario(String nome) {
        this(nome, Integer.MAX_VALUE); // sem prioridade = muito baixa
    }

    public Usuario(String nome, int prioridade) {
        this.nome = nome;
        this.prioridade = prioridade;
    }

    public String getNome() { return nome; }
    public int getPrioridade() { return prioridade; }

    @Override
    public String toString() {
        return nome + " (prioridade " + prioridade + ")";
    }
}

