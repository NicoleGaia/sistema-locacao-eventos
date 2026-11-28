package ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import java.awt.GridLayout;
import java.util.ArrayList;

import model.Equipamento;
import model.Locacao;
import service.SistemaLocacao;

import exception.EntidadeNaoEncontradaException;
import exception.EquipamentoDuplicadoException;
import exception.EquipamentoIndisponivelException;

public class TelaLocacoes {
    private final SistemaLocacao sistemaLocacao; // mantém a referência

    // construtor que recebe a instância da Main
    public TelaLocacoes(SistemaLocacao sistemaLocacao) {
        this.sistemaLocacao = sistemaLocacao;
        janelaLocacoes();
    }

    // método para criar a janela principal de locações
    public void janelaLocacoes() {
        JFrame janelaLocacoes = new JFrame("Locações");
        janelaLocacoes.setSize(600, 400);
        janelaLocacoes.setLocationRelativeTo(null);

        JPanel painelLocacoes = new JPanel(new GridLayout(9, 3, 10, 10));

        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar Locação");
        painelLocacoes.add(cadastrar);
        cadastrar.addActionListener(e -> {
            formCadastrarLocacao();
        });
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        JButton consultar = new JButton("Consultar Locações");
        painelLocacoes.add(consultar);
        consultar.addActionListener(e -> {
            consultarLocacoes();
        });
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        JButton historico = new JButton("Histórico por Cliente");
        painelLocacoes.add(historico);
        historico.addActionListener(e -> {
            historicoCliente();
        });
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        JButton devolver = new JButton("Devolver Equipamentos");
        painelLocacoes.add(devolver);
        devolver.addActionListener(e -> {
            devolverEquipamentos();
        });
        painelLocacoes.add(new JLabel(""));

        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));
        painelLocacoes.add(new JLabel(""));

        janelaLocacoes.add(painelLocacoes);
        janelaLocacoes.setVisible(true);
    }

    // método para janela de cadastro de locação
    public void formCadastrarLocacao() {
        JFrame janelaCadastro = new JFrame("Cadastro de Locação");
        janelaCadastro.setSize(600, 400);
        janelaCadastro.setLocationRelativeTo(null);

        JPanel painelCadastro = new JPanel(new GridLayout(6, 4, 10, 10));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        JTextField cpf = new JTextField(15);
        painelCadastro.add(new JLabel("CPF:"));
        painelCadastro.add(cpf);
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        JTextField equipamentos = new JTextField(15);
        painelCadastro.add(new JLabel("EQUIPAMENTOS:"));
        painelCadastro.add(equipamentos);
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        JTextField dias = new JTextField(15);
        painelCadastro.add(new JLabel("DIAS:"));
        painelCadastro.add(dias);
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar");
        painelCadastro.add(cadastrar);
        cadastrar.addActionListener(e -> {
            try {
                // recupera os dados inseridos
                String cpfCliente = cpf.getText();
                int qtdDias = Integer.parseInt(dias.getText());

                // separa os códigos informados por vírgula
                ArrayList<String> idsEquipamentos = new ArrayList<>();// armazena os códigos para passar ao serviço

                String[] codigos = equipamentos.getText().split(","); // divide o texto nos códigos individuais

                for (String codigo : codigos) {
                    idsEquipamentos.add(codigo.trim()); // remove espaços antes e depois de cada código
                }

                // registra a locação no sistema
                sistemaLocacao.cadastrarLocacao(cpfCliente, qtdDias, idsEquipamentos);

                JOptionPane.showMessageDialog(janelaCadastro, "Locação cadastrada com sucesso!");

                // limpa os campos após o cadastro
                cpf.setText("");
                equipamentos.setText("");
                dias.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaCadastro, "Quantidade de dias deve ser um número inteiro!");

            } catch (EntidadeNaoEncontradaException | EquipamentoDuplicadoException | EquipamentoIndisponivelException
                    | IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(janelaCadastro, ex.getMessage());
            }
        });
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));

        janelaCadastro.add(painelCadastro);
        janelaCadastro.setVisible(true);
    }

    // método para janela de escolha do tipo da consulta de locações
    public void consultarLocacoes() {
        JFrame janelaConsulta = new JFrame("Consultar Locações");
        janelaConsulta.setSize(600, 400);
        janelaConsulta.setLocationRelativeTo(null);

        JPanel painelConsulta = new JPanel(new GridLayout(5, 3, 10, 10));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        JButton consultarId = new JButton("Consultar por ID");
        painelConsulta.add(consultarId);
        consultarId.addActionListener(e -> {
            consultarLocacaoPorId();
        });
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        JButton listarAtivas = new JButton("Listar Locações Ativas");
        painelConsulta.add(listarAtivas);
        listarAtivas.addActionListener(e -> {
            listarLocacoesAtivas();
        });
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        janelaConsulta.add(painelConsulta);
        janelaConsulta.setVisible(true);
    }

    // método para janela para consultar uma locação por ID
    public void consultarLocacaoPorId() {
        JFrame janelaConsulta = new JFrame("Consultar Locação por ID");
        janelaConsulta.setSize(600, 300);
        janelaConsulta.setLocationRelativeTo(null);

        JPanel painelConsulta = new JPanel(new GridLayout(5, 4, 10, 10));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel("ID:"));
        JTextField id = new JTextField(15);
        painelConsulta.add(id);
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        JButton consultar = new JButton("Consultar");
        painelConsulta.add(consultar);

        consultar.addActionListener(e -> {
            try {
                Locacao locacao = sistemaLocacao.buscarLocacao(id.getText());

                // recupera os dados da locação
                String resultado = "ID: " + locacao.getId()
                        + "\nCliente: " + locacao.getCliente().getNome()
                        + "\nCPF: " + locacao.getCliente().getCpf()
                        + "\nDias: " + locacao.getQtdDias()
                        + "\nSituação: " + (locacao.getAtiva() ? "Ativa" : "Encerrada");

                resultado += "\n\nEQUIPAMENTOS:";

                // percorre os equipamentos e calcula seus valores individuais
                for (Equipamento eq : locacao.getEquipamentos()) {
                    resultado += "\n" + eq.getId()
                            + " - " + eq.getDescricao()
                            + " - R$ " + eq.calcularDiaria(locacao.getQtdDias());
                }

                resultado += "\n\nValor total: R$ " + locacao.calcularTotal();

                JOptionPane.showMessageDialog(janelaConsulta, resultado);

            } catch (EntidadeNaoEncontradaException ex) {
                JOptionPane.showMessageDialog(janelaConsulta, ex.getMessage());
            }
        });
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        janelaConsulta.add(painelConsulta);
        janelaConsulta.setVisible(true);
    }

    // método para janela para listar as locações ativas
    public void listarLocacoesAtivas() {
        JFrame janelaAtivas = new JFrame("Locações Ativas");
        janelaAtivas.setSize(700, 400);
        janelaAtivas.setLocationRelativeTo(null);

        ArrayList<Locacao> locacoes = sistemaLocacao.locacoesAtivas();

        if (locacoes.isEmpty()) {
            JOptionPane.showMessageDialog(janelaAtivas,
                    "Nenhuma locação ativa.");
            return;
        }

        JPanel painelAtivas = new JPanel(new GridLayout(0, 4, 10, 10));

        painelAtivas.add(new JLabel("ID"));
        painelAtivas.add(new JLabel("CLIENTE"));
        painelAtivas.add(new JLabel("DIAS"));
        painelAtivas.add(new JLabel("VALOR TOTAL"));

        // percorre as locações e adiciona os dados ao painel
        for (Locacao locacao : locacoes) {
            painelAtivas.add(new JLabel(locacao.getId()));
            painelAtivas.add(new JLabel(locacao.getCliente().getNome()));
            painelAtivas.add(new JLabel(String.valueOf(locacao.getQtdDias())));
            painelAtivas.add(new JLabel(String.valueOf(locacao.calcularTotal())));
        }

        janelaAtivas.add(painelAtivas);
        janelaAtivas.setVisible(true);
    }

    // método para janela para consultar o histórico de locações por cliente
    public void historicoCliente() {
        JFrame janelaHistorico = new JFrame("Histórico de Locações por Cliente");
        janelaHistorico.setSize(600, 300);
        janelaHistorico.setLocationRelativeTo(null);

        JPanel painelHistorico = new JPanel(new GridLayout(5, 4, 10, 10));

        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));

        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel("CPF:"));
        JTextField cpf = new JTextField(15);
        painelHistorico.add(cpf);
        painelHistorico.add(new JLabel(""));

        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));

        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        JButton consultar = new JButton("Consultar");
        painelHistorico.add(consultar);

        consultar.addActionListener(e -> {
            String cpfCliente = cpf.getText();

            // recupera todas as locações do cliente
            ArrayList<Locacao> locacoes = sistemaLocacao.historicoCliente(cpfCliente);

            if (locacoes.isEmpty()) {
                JOptionPane.showMessageDialog(janelaHistorico,
                        "Nenhuma locação encontrada para este CPF.");
                return;
            }

            // monta o histórico com as informações de cada locação e exibe
            String resultado = "HISTÓRICO DE LOCAÇÕES\n";

            for (Locacao locacao : locacoes) {
                resultado += "\nID: " + locacao.getId()
                        + "\nCliente: " + locacao.getCliente().getNome()
                        + "\nDias: " + locacao.getQtdDias()
                        + "\nSituação: " + (locacao.getAtiva() ? "Ativa" : "Encerrada")
                        + "\nValor total: R$ " + locacao.calcularTotal()
                        + "\n----------------------------\n";
            }

            JOptionPane.showMessageDialog(janelaHistorico, resultado);
        });
        painelHistorico.add(new JLabel(""));

        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));
        painelHistorico.add(new JLabel(""));

        janelaHistorico.add(painelHistorico);
        janelaHistorico.setVisible(true);
    }

    // método para janela para devolver os equipamentos e encerrar a locação
    public void devolverEquipamentos() {
        JFrame janelaDevolucao = new JFrame("Devolução de Equipamentos");
        janelaDevolucao.setSize(600, 350);
        janelaDevolucao.setLocationRelativeTo(null);

        JPanel painelDevolucao = new JPanel(new GridLayout(6, 4, 10, 10));

        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));

        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel("ID LOCAÇÃO:"));
        JTextField id = new JTextField(15);
        painelDevolucao.add(id);
        painelDevolucao.add(new JLabel(""));

        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel("DIAS DE USO:"));
        JTextField dias = new JTextField(15);
        painelDevolucao.add(dias);
        painelDevolucao.add(new JLabel(""));

        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));

        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        JButton devolver = new JButton("Devolver");
        painelDevolucao.add(devolver);

        devolver.addActionListener(e -> {
            try {
                // recupera os dados informados
                String idLocacao = id.getText();
                int diasUso = Integer.parseInt(dias.getText());

                // busca locação e recupera o valor original
                Locacao locacao = sistemaLocacao.buscarLocacao(idLocacao);
                double valorOriginal = locacao.calcularTotal();

                // encerra locação e calcula a multa
                double valorMulta = sistemaLocacao.encerrarLocacao(idLocacao, diasUso);

                // calcula o valor total
                double valorTotal = valorOriginal + valorMulta;

                // exibe a devolução em um dialog
                String resultado = "Devolução realizada com sucesso!"
                        + "\nLocação: " + locacao.getId()
                        + "\nCliente: " + locacao.getCliente().getNome()
                        + "\nDias contratados: " + locacao.getQtdDias()
                        + "\nDias utilizados: " + diasUso
                        + "\nValor original: R$ " + String.format("%.2f", valorOriginal)
                        + "\nAdicional por atraso: R$ " + String.format("%.2f", valorMulta)
                        + "\nValor final: R$ " + String.format("%.2f", valorTotal);

                JOptionPane.showMessageDialog(janelaDevolucao, resultado);

                // limpa os campos após a devolução
                id.setText("");
                dias.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaDevolucao,
                        "A quantidade de dias deve ser um número inteiro!");

            } catch (EntidadeNaoEncontradaException | IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(janelaDevolucao, ex.getMessage());
            }
        });
        painelDevolucao.add(new JLabel(""));

        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));
        painelDevolucao.add(new JLabel(""));

        janelaDevolucao.add(painelDevolucao);
        janelaDevolucao.setVisible(true);
    }
}