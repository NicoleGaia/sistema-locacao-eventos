package ui;

import javax.swing.JFrame;

import service.SistemaLocacao;

public class TelaLocacoes {
    private final SistemaLocacao sistemaLocacao; // mantém a referência

    public TelaLocacoes(SistemaLocacao sistemaLocacao) {
        this.sistemaLocacao = sistemaLocacao;

        JFrame janelaLocacoes = new JFrame("Locações");
        janelaLocacoes.setSize(600, 400);
        janelaLocacoes.setLocationRelativeTo(null);
        janelaLocacoes.setVisible(true);
    }
}
