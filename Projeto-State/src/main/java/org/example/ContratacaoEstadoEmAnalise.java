package org.example;

public class ContratacaoEstadoEmAnalise extends ContratacaoEstado{

    private ContratacaoEstadoEmAnalise() {};
    private static ContratacaoEstadoEmAnalise instance = new ContratacaoEstadoEmAnalise();
    public static ContratacaoEstadoEmAnalise getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Contratação sendo analisada";
    }

    public boolean aprovar(Contratacao contratacao){
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        return true;
    }

    public boolean recusar(Contratacao contratacao){
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        return true;
    }
}
