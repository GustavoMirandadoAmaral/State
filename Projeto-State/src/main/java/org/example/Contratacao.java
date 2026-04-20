package org.example;

public class Contratacao {

    private ContratacaoEstado estado;

    public Contratacao(){this.estado = ContratacaoEstadoAberta.getInstance();}

    public void setEstado(ContratacaoEstado estado){
        this.estado = estado;
    }

    public boolean abrir(){return estado.abrir(this);}

    public boolean emAnalise(){return estado.emAnalise(this);}

    public boolean aprovar(){return estado.aprovar(this);}

    public boolean recusar(){return estado.recusar(this);}

    public boolean cancelar(){return estado.cancelar(this);}

    public boolean concluir(){return estado.concluir(this);}

    public ContratacaoEstado getEstado(){return estado;}
}
