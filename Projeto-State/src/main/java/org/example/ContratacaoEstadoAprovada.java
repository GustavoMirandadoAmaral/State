package org.example;

public class ContratacaoEstadoAprovada extends ContratacaoEstado{

    private ContratacaoEstadoAprovada() {};
    private static ContratacaoEstadoAprovada instance = new ContratacaoEstadoAprovada();
    public static ContratacaoEstadoAprovada getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Contratação aprovada com sucesso \n Parabéns!!";
    }

    public boolean concluir(Contratacao contratacao){
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        return true;
    }

    public boolean cancelar(Contratacao contratacao){
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        return true;
    }
}
