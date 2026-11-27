package ui;

import javax.swing.JFrame;

import service.SistemaLocacao;

public class TelaEquipamentos {
    private final SistemaLocacao sistemaLocacao; // mantém a referência

    public TelaEquipamentos(SistemaLocacao sistemaLocacao) {
        this.sistemaLocacao = sistemaLocacao;

        JFrame janelaEquipamentos = new JFrame("Equipamentos");
        janelaEquipamentos.setSize(600, 400);
        janelaEquipamentos.setLocationRelativeTo(null);
        janelaEquipamentos.setVisible(true);
    }
}
