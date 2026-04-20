package org.example;

public class ContratacaoEstadoAberta extends ContratacaoEstado{

    private ContratacaoEstadoAberta() {};
    private static ContratacaoEstadoAberta instance = new ContratacaoEstadoAberta();
    public static ContratacaoEstadoAberta getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Contratação aberta";
    }

    public boolean emAnalise(Contratacao contratacao){
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        return true;
    }

    public boolean cancelar(Contratacao contratacao){
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        return true;
    }
}
