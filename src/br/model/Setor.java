package br.model;

public abstract class Setor {

    protected final String nome;

    public Setor(String nome) {
        this.nome = nome;
    }

    public abstract void adicionar(Usuario u);
    public abstract Usuario atender();
    public abstract void mostrar();

    public String getNome() { return nome; }
}

