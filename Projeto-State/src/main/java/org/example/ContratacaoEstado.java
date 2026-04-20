package org.example;

public abstract class ContratacaoEstado {

    public abstract String getEstado();

    public boolean abrir(Contratacao contratacao){return false;}

    public boolean emAnalise(Contratacao contratacao){return false;}

    public boolean aprovar(Contratacao contratacao){return false;}

    public boolean recusar(Contratacao contratacao){return false;}

    public boolean cancelar(Contratacao contratacao){return false;}

    public boolean concluir(Contratacao contratacao){return false;}

}
