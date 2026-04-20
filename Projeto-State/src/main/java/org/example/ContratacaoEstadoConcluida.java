package org.example;

public class ContratacaoEstadoConcluida extends ContratacaoEstado{

    private ContratacaoEstadoConcluida() {};
    private static ContratacaoEstadoConcluida instance = new ContratacaoEstadoConcluida();
    public static ContratacaoEstadoConcluida getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Contratação concluída com sucesso \n Parabéns!!";
    }

}
