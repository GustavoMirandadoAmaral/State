package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContratacaoTest {

    Contratacao contratacao;

    @BeforeEach
    public void setUp() {
        contratacao = new Contratacao();
    }

    // Estado Aberta
    @Test
    public void naoDeveAbrirContratacaoAberta() {
        contratacao.setEstado(ContratacaoEstadoAberta.getInstance());
        assertFalse(contratacao.abrir());
    }

    @Test
    public void deveColocarContratacaoAbertaEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoAberta.getInstance());
        assertTrue(contratacao.emAnalise());
        assertEquals(ContratacaoEstadoEmAnalise.getInstance(), contratacao.getEstado());
    }

    @Test
    public void deveCancelarContratacaoAberta() {
        contratacao.setEstado(ContratacaoEstadoAberta.getInstance());
        assertTrue(contratacao.cancelar());
        assertEquals(ContratacaoEstadoCancelada.getInstance(), contratacao.getEstado());
    }

    @Test
    public void naoDeveAprovarContratacaoAberta() {
        contratacao.setEstado(ContratacaoEstadoAberta.getInstance());
        assertFalse(contratacao.aprovar());
    }

    @Test
    public void naoDeveRecusarContratacaoAberta() {
        contratacao.setEstado(ContratacaoEstadoAberta.getInstance());
        assertFalse(contratacao.recusar());
    }

    @Test
    public void naoDeveConcluirContratacaoAberta() {
        contratacao.setEstado(ContratacaoEstadoAberta.getInstance());
        assertFalse(contratacao.concluir());
    }

    // Estado EmAnalise
    @Test
    public void naoDeveAbrirContratacaoEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        assertFalse(contratacao.abrir());
    }

    @Test
    public void naoDeveColocarContratacaoEmAnaliseEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        assertFalse(contratacao.emAnalise());
    }

    @Test
    public void deveAprovarContratacaoEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        assertTrue(contratacao.aprovar());
        assertEquals(ContratacaoEstadoAprovada.getInstance(), contratacao.getEstado());
    }

    @Test
    public void deveRecusarContratacaoEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        assertTrue(contratacao.recusar());
        assertEquals(ContratacaoEstadoRecusada.getInstance(), contratacao.getEstado());
    }

    @Test
    public void naoDeveCancelarContratacaoEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        assertFalse(contratacao.cancelar());
    }

    @Test
    public void naoDeveConcluirContratacaoEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoEmAnalise.getInstance());
        assertFalse(contratacao.concluir());
    }

    // Estado Aprovada
    @Test
    public void naoDeveAbrirContratacaoAprovada() {
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        assertFalse(contratacao.abrir());
    }

    @Test
    public void naoDeveColocarContratacaoAprovadaEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        assertFalse(contratacao.emAnalise());
    }

    @Test
    public void naoDeveAprovarContratacaoAprovada() {
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        assertFalse(contratacao.aprovar());
    }

    @Test
    public void naoDeveRecusarContratacaoAprovada() {
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        assertFalse(contratacao.recusar());
    }

    @Test
    public void deveCancelarContratacaoAprovada() {
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        assertTrue(contratacao.cancelar());
        assertEquals(ContratacaoEstadoCancelada.getInstance(), contratacao.getEstado());
    }

    @Test
    public void deveConcluirContratacaoAprovada() {
        contratacao.setEstado(ContratacaoEstadoAprovada.getInstance());
        assertTrue(contratacao.concluir());
        assertEquals(ContratacaoEstadoConcluida.getInstance(), contratacao.getEstado());
    }

    // Estado Recusada
    @Test
    public void naoDeveAbrirContratacaoRecusada() {
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        assertFalse(contratacao.abrir());
    }

    @Test
    public void naoDeveColocarContratacaoRecusadaEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        assertFalse(contratacao.emAnalise());
    }

    @Test
    public void naoDeveAprovarContratacaoRecusada() {
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        assertFalse(contratacao.aprovar());
    }

    @Test
    public void naoDeveRecusarContratacaoRecusada() {
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        assertFalse(contratacao.recusar());
    }

    @Test
    public void naoDeveCancelarContratacaoRecusada() {
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        assertFalse(contratacao.cancelar());
    }

    @Test
    public void naoDeveConcluirContratacaoRecusada() {
        contratacao.setEstado(ContratacaoEstadoRecusada.getInstance());
        assertFalse(contratacao.concluir());
    }

    // Estado Cancelada
    @Test
    public void naoDeveAbrirContratacaoCancelada() {
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        assertFalse(contratacao.abrir());
    }

    @Test
    public void naoDeveColocarContratacaoCanceladaEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        assertFalse(contratacao.emAnalise());
    }

    @Test
    public void naoDeveAprovarContratacaoCancelada() {
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        assertFalse(contratacao.aprovar());
    }

    @Test
    public void naoDeveRecusarContratacaoCancelada() {
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        assertFalse(contratacao.recusar());
    }

    @Test
    public void naoDeveCancelarContratacaoCancelada() {
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        assertFalse(contratacao.cancelar());
    }

    @Test
    public void naoDeveConcluirContratacaoCancelada() {
        contratacao.setEstado(ContratacaoEstadoCancelada.getInstance());
        assertFalse(contratacao.concluir());
    }

    // Estado Concluida
    @Test
    public void naoDeveAbrirContratacaoConcluida() {
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        assertFalse(contratacao.abrir());
    }

    @Test
    public void naoDeveColocarContratacaoConcluidaEmAnalise() {
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        assertFalse(contratacao.emAnalise());
    }

    @Test
    public void naoDeveAprovarContratacaoConcluida() {
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        assertFalse(contratacao.aprovar());
    }

    @Test
    public void naoDeveRecusarContratacaoConcluida() {
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        assertFalse(contratacao.recusar());
    }

    @Test
    public void naoDeveCancelarContratacaoConcluida() {
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        assertFalse(contratacao.cancelar());
    }

    @Test
    public void naoDeveConcluirContratacaoConcluida() {
        contratacao.setEstado(ContratacaoEstadoConcluida.getInstance());
        assertFalse(contratacao.concluir());
    }
}