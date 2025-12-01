package br.model;

import java.util.ArrayList;
import java.util.List;

public class Sistema {

    private SetorFila suporte = new SetorFila("Central de Suporte");
    private SetorPilha laboratorio = new SetorPilha("Laboratório de Projetos");
    private SetorPrioridade secretaria = new SetorPrioridade("Secretaria Acadêmica");

    private List<Usuario> historico = new ArrayList<>();

    public void registrarSuporte(Usuario u) { suporte.adicionar(u); }
    public void registrarLaboratorio(Usuario u) { laboratorio.adicionar(u); }
    public void registrarSecretaria(Usuario u) { secretaria.adicionar(u); }

    public Usuario atender(String setor) {
        Usuario u = null;
        switch (setor.toLowerCase()) {
            case "suporte": u = suporte.atender(); break;
            case "laboratorio": u = laboratorio.atender(); break;
            case "secretaria": u = secretaria.atender(); break;
        }
        if (u != null) historico.add(u);
        return u;
    }

    public void mostrarEstados() {
        suporte.mostrar();
        laboratorio.mostrar();
        secretaria.mostrar();
    }

    public void mostrarHistorico() {
        System.out.println("Histórico: " + historico);
    }
}

