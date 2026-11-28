package ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import java.awt.GridLayout;
import java.util.ArrayList;

import model.EquipamentoSom;
import model.Equipamento;
import model.EquipamentoIluminacao;
import model.EquipamentoProjecao;

import exception.EntidadeNaoEncontradaException;

import service.SistemaLocacao;

public class TelaEquipamentos {
    private final SistemaLocacao sistemaLocacao; // mantém a referência

    // construtor que recebe instância da Main
    public TelaEquipamentos(SistemaLocacao sistemaLocacao) {
        this.sistemaLocacao = sistemaLocacao;
        janelaEquipamentos();
    }

    public void janelaEquipamentos() {
        JFrame janelaEquipamentos = new JFrame("Equipamentos");
        janelaEquipamentos.setSize(600, 400);
        janelaEquipamentos.setLocationRelativeTo(null);

        JPanel painelEquipamentos = new JPanel(new GridLayout(11, 3, 10, 10));

        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar Equipamento");
        painelEquipamentos.add(cadastrar);
        cadastrar.addActionListener(e -> {
            selecionarTipoEquip();
        });
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        JButton listarEquipamentos = new JButton("Listar Equipamentos");
        painelEquipamentos.add(listarEquipamentos);
        listarEquipamentos.addActionListener(e -> {
            listarEquipamentos();
        });
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        JButton consultar = new JButton("Consultar por Código");
        painelEquipamentos.add(consultar);
        consultar.addActionListener(e -> {
            consultarCodigo();
        });
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        JButton listarDisponiveis = new JButton("Listar Disponíveis");
        painelEquipamentos.add(listarDisponiveis);
        listarDisponiveis.addActionListener(e -> {
            listarDisponiveis();
        });
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        JButton consultarValor = new JButton("Consultar Valor por Dias");
        painelEquipamentos.add(consultarValor);
        consultarValor.addActionListener(e -> {
            formConsultarValorEquipamento();
        });
        painelEquipamentos.add(new JLabel(""));

        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));
        painelEquipamentos.add(new JLabel(""));

        janelaEquipamentos.add(painelEquipamentos);

        janelaEquipamentos.setVisible(true);

    }

    // método para janela para selecionar o tipo de equipamento para cadastrar
    public void selecionarTipoEquip() {
        JFrame janelaCadastro = new JFrame("Cadastrar Equipamento");
        janelaCadastro.setSize(600, 400);
        janelaCadastro.setLocationRelativeTo(null);

        JPanel painelCadastro = new JPanel(new GridLayout(7, 3, 10, 10));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        JButton som = new JButton("Som");
        painelCadastro.add(som);
        som.addActionListener(e -> {
            formCadastrarSom();
        });
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        JButton iluminacao = new JButton("Iluminação");
        painelCadastro.add(iluminacao);
        iluminacao.addActionListener(e -> {
            formCadastrarIluminacao();
        });
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        JButton projecao = new JButton("Projeção");
        painelCadastro.add(projecao);
        projecao.addActionListener(e -> {
            formCadastrarProjecao();
        });
        painelCadastro.add(new JLabel(""));

        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));
        painelCadastro.add(new JLabel(""));

        janelaCadastro.add(painelCadastro);
        janelaCadastro.setVisible(true);
    }

    // método para janela de cadastro de equipamento de som
    public void formCadastrarSom() {
        JFrame janelaCadastroSom = new JFrame("Cadastro de Equipamento de Som");
        janelaCadastroSom.setSize(600, 400);
        janelaCadastroSom.setLocationRelativeTo(null);

        JPanel painelCadastroSom = new JPanel(new GridLayout(8, 4, 10, 10));

        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        JTextField id = new JTextField(15);
        painelCadastroSom.add(new JLabel("CÓDIGO:"));
        painelCadastroSom.add(id);
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        JTextField descricao = new JTextField(15);
        painelCadastroSom.add(new JLabel("DESCRIÇÃO:"));
        painelCadastroSom.add(descricao);
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        JTextField diaria = new JTextField(15);
        painelCadastroSom.add(new JLabel("VALOR DIÁRIA:"));
        painelCadastroSom.add(diaria);
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        JTextField potencia = new JTextField(15);
        painelCadastroSom.add(new JLabel("POTÊNCIA:"));
        painelCadastroSom.add(potencia);
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        JTextField canais = new JTextField(15);
        painelCadastroSom.add(new JLabel("CANAIS:"));
        painelCadastroSom.add(canais);
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar");
        painelCadastroSom.add(cadastrar);
        cadastrar.addActionListener(e -> {
            try {
                // recupera os dados inseridos e converte os valores
                String idSom = id.getText();
                String descricaoSom = descricao.getText();
                double diariaSom = Double.parseDouble(diaria.getText());
                int potenciaSom = Integer.parseInt(potencia.getText());
                int canaisSom = Integer.parseInt(canais.getText());

                EquipamentoSom equipamento = new EquipamentoSom(
                        idSom, descricaoSom, diariaSom, potenciaSom, canaisSom);

                sistemaLocacao.cadastrarEquipamento(equipamento);

                JOptionPane.showMessageDialog(janelaCadastroSom, "Equipamento de som cadastrado com sucesso!");

                // limpa os campos após o cadastro
                id.setText("");
                descricao.setText("");
                diaria.setText("");
                potencia.setText("");
                canais.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaCadastroSom,
                        "Valor deve ser numérico! Verifique a diária, potência e quantidade de canais.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(janelaCadastroSom, ex.getMessage());
            }
        });
        painelCadastroSom.add(new JLabel(""));

        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));
        painelCadastroSom.add(new JLabel(""));

        janelaCadastroSom.add(painelCadastroSom);
        janelaCadastroSom.setVisible(true);
    }

    // método para janela de cadastro de equipamento de iluminação
    public void formCadastrarIluminacao() {
        JFrame janelaCadastroIluminacao = new JFrame("Cadastro de Equipamento de Iluminação");
        janelaCadastroIluminacao.setSize(600, 400);
        janelaCadastroIluminacao.setLocationRelativeTo(null);

        JPanel painelCadastroIluminacao = new JPanel(new GridLayout(8, 4, 10, 10));

        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        JTextField id = new JTextField(15);
        painelCadastroIluminacao.add(new JLabel("CÓDIGO:"));
        painelCadastroIluminacao.add(id);
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        JTextField descricao = new JTextField(15);
        painelCadastroIluminacao.add(new JLabel("DESCRIÇÃO:"));
        painelCadastroIluminacao.add(descricao);
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        JTextField diaria = new JTextField(15);
        painelCadastroIluminacao.add(new JLabel("VALOR DIÁRIA:"));
        painelCadastroIluminacao.add(diaria);
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        JTextField tipo = new JTextField(15);
        painelCadastroIluminacao.add(new JLabel("TIPO:"));
        painelCadastroIluminacao.add(tipo);
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        JTextField potencia = new JTextField(15);
        painelCadastroIluminacao.add(new JLabel("POTÊNCIA (W):"));
        painelCadastroIluminacao.add(potencia);
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar");
        painelCadastroIluminacao.add(cadastrar);
        cadastrar.addActionListener(e -> {
            try {
                // recupera os dados inseridos e converte os valores
                String idIluminacao = id.getText();
                String descricaoIluminacao = descricao.getText();
                double diariaIluminacao = Double.parseDouble(diaria.getText());
                String tipoIluminacao = tipo.getText();
                int potenciaIluminacao = Integer.parseInt(potencia.getText());

                EquipamentoIluminacao equipamento = new EquipamentoIluminacao(
                        idIluminacao, descricaoIluminacao, diariaIluminacao,
                        tipoIluminacao, potenciaIluminacao);

                sistemaLocacao.cadastrarEquipamento(equipamento);

                JOptionPane.showMessageDialog(janelaCadastroIluminacao,
                        "Equipamento de iluminação cadastrado com sucesso!");

                // limpa os campos após o cadastro
                id.setText("");
                descricao.setText("");
                diaria.setText("");
                tipo.setText("");
                potencia.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaCadastroIluminacao,
                        "Valor deve ser numérico! Verifique a diária e a potência.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(janelaCadastroIluminacao, ex.getMessage());
            }
        });
        painelCadastroIluminacao.add(new JLabel(""));

        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));
        painelCadastroIluminacao.add(new JLabel(""));

        janelaCadastroIluminacao.add(painelCadastroIluminacao);
        janelaCadastroIluminacao.setVisible(true);
    }

    // método para janela de cadastro de equipamento de projeção
    public void formCadastrarProjecao() {
        JFrame janelaCadastroProjecao = new JFrame("Cadastro de Equipamento de Projeção");
        janelaCadastroProjecao.setSize(600, 400);
        janelaCadastroProjecao.setLocationRelativeTo(null);

        JPanel painelCadastroProjecao = new JPanel(new GridLayout(8, 4, 10, 10));

        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        JTextField id = new JTextField(15);
        painelCadastroProjecao.add(new JLabel("CÓDIGO:"));
        painelCadastroProjecao.add(id);
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        JTextField descricao = new JTextField(15);
        painelCadastroProjecao.add(new JLabel("DESCRIÇÃO:"));
        painelCadastroProjecao.add(descricao);
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        JTextField diaria = new JTextField(15);
        painelCadastroProjecao.add(new JLabel("VALOR DIÁRIA:"));
        painelCadastroProjecao.add(diaria);
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        JTextField resolucao = new JTextField(15);
        painelCadastroProjecao.add(new JLabel("RESOLUÇÃO:"));
        painelCadastroProjecao.add(resolucao);
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        JTextField lumens = new JTextField(15);
        painelCadastroProjecao.add(new JLabel("LÚMENS:"));
        painelCadastroProjecao.add(lumens);
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar");
        painelCadastroProjecao.add(cadastrar);
        cadastrar.addActionListener(e -> {
            try {
                // recupera os dados inseridos e converte os valores
                String idProjecao = id.getText();
                String descricaoProjecao = descricao.getText();
                double diariaProjecao = Double.parseDouble(diaria.getText());
                String resolucaoProjecao = resolucao.getText();
                int lumensProjecao = Integer.parseInt(lumens.getText());

                EquipamentoProjecao equipamento = new EquipamentoProjecao(
                        idProjecao, descricaoProjecao, diariaProjecao,
                        resolucaoProjecao, lumensProjecao);

                sistemaLocacao.cadastrarEquipamento(equipamento);

                JOptionPane.showMessageDialog(janelaCadastroProjecao,
                        "Equipamento de projeção cadastrado com sucesso!");

                // limpa os campos após o cadastro
                id.setText("");
                descricao.setText("");
                diaria.setText("");
                resolucao.setText("");
                lumens.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaCadastroProjecao,
                        "Valor deve ser numérico! Verifique a diária e os lúmens.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(janelaCadastroProjecao, ex.getMessage());
            }
        });
        painelCadastroProjecao.add(new JLabel(""));

        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));
        painelCadastroProjecao.add(new JLabel(""));

        janelaCadastroProjecao.add(painelCadastroProjecao);
        janelaCadastroProjecao.setVisible(true);
    }

    // método para janela para listar todos os equipamentos
    public void listarEquipamentos() {
        JFrame janelaLista = new JFrame("Lista de Equipamentos");
        janelaLista.setSize(1100, 400);
        janelaLista.setLocationRelativeTo(null);

        // array que recebe todos equipamentos por polimorfismo
        ArrayList<Equipamento> equipamentos = sistemaLocacao.listaEquipamentos();

        if (equipamentos.isEmpty()) {
            JOptionPane.showMessageDialog(janelaLista, "Nenhum equipamento cadastrado.");
            return;
        }

        JPanel painelLista = new JPanel(new GridLayout(0, 6, 10, 10));

        painelLista.add(new JLabel("CÓDIGO"));
        painelLista.add(new JLabel("CATEGORIA"));
        painelLista.add(new JLabel("DESCRIÇÃO"));
        painelLista.add(new JLabel("DIÁRIA"));
        painelLista.add(new JLabel("CARACTERÍSTICAS"));
        painelLista.add(new JLabel("DISPONÍVEL"));

        for (Equipamento eq : equipamentos) {

            String categoria = "";
            String caracteristicas = "";

            // identifica as características específicas para exibir
            if (eq instanceof EquipamentoSom) {
                EquipamentoSom som = (EquipamentoSom) eq;
                categoria = "Som";
                caracteristicas = som.getPotencia() + " W, "
                        + som.getQtdAudio() + " canais";

            } else if (eq instanceof EquipamentoIluminacao) {
                EquipamentoIluminacao iluminacao = (EquipamentoIluminacao) eq;
                categoria = "Iluminação";
                caracteristicas = iluminacao.getTipoIluminacao() + ", "
                        + iluminacao.getPotencia() + " W";

            } else if (eq instanceof EquipamentoProjecao) {
                EquipamentoProjecao projecao = (EquipamentoProjecao) eq;
                categoria = "Projeção";
                caracteristicas = projecao.getResolucao() + ", "
                        + projecao.getLuminosidade() + " lúmens";
            }

            painelLista.add(new JLabel(eq.getId()));
            painelLista.add(new JLabel(categoria));
            painelLista.add(new JLabel(eq.getDescricao()));
            painelLista.add(new JLabel(String.format("R$ %.2f", eq.getValorDiaria())));
            painelLista.add(new JLabel(caracteristicas));
            painelLista.add(new JLabel(eq.getDisponivel() ? "Sim" : "Não"));
        }

        janelaLista.add(painelLista);
        janelaLista.setVisible(true);
    }

    // método para janela consultar equipamento pelo código
    public void consultarCodigo() {
        JFrame janelaConsulta = new JFrame("Consultar Equipamento por Código");
        janelaConsulta.setSize(600, 300);
        janelaConsulta.setLocationRelativeTo(null);

        JPanel painelConsulta = new JPanel(new GridLayout(5, 4, 10, 10));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel("CÓDIGO:"));
        JTextField codigo = new JTextField(15);
        painelConsulta.add(codigo);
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
                // busca o equipamento cadastrado pelo código
                Equipamento equipamento = sistemaLocacao.buscarEquipamento(codigo.getText());

                // monta os dados do equipamento para exibir
                String resultado = "Código: " + equipamento.getId() +
                        "\nDescrição: " + equipamento.getDescricao() +
                        "\nValor da diária: R$ " + String.format("%.2f", equipamento.getValorDiaria()) +
                        "\nDisponível: " + (equipamento.getDisponivel() ? "Sim" : "Não");

                // identifica as características para exibir
                if (equipamento instanceof EquipamentoSom) {
                    EquipamentoSom som = (EquipamentoSom) equipamento;

                    resultado += "\nCategoria: Som" +
                            "\nPotência: " + som.getPotencia() + " W" +
                            "\nCanais de áudio: " + som.getQtdAudio();

                } else if (equipamento instanceof EquipamentoIluminacao) {
                    EquipamentoIluminacao iluminacao = (EquipamentoIluminacao) equipamento;

                    resultado += "\nCategoria: Iluminação" +
                            "\nTipo: " + iluminacao.getTipoIluminacao() +
                            "\nPotência: " + iluminacao.getPotencia() + " W";

                } else if (equipamento instanceof EquipamentoProjecao) {
                    EquipamentoProjecao projecao = (EquipamentoProjecao) equipamento;

                    resultado += "\nCategoria: Projeção" +
                            "\nResolução: " + projecao.getResolucao() +
                            "\nLuminosidade: " + projecao.getLuminosidade() + " lúmens";
                }

                // exibe os dados do equipamento em um dialog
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

    // método para janela para listar os equipamentos disponíveis
    public void listarDisponiveis() {
        JFrame janelaDisponiveis = new JFrame("Equipamentos Disponíveis");
        janelaDisponiveis.setSize(800, 400);
        janelaDisponiveis.setLocationRelativeTo(null);

        // recupera os equipamentos disponíveis
        ArrayList<Equipamento> equipamentos = sistemaLocacao.listarEquipamentosDisponiveis();

        if (equipamentos.isEmpty()) {
            JOptionPane.showMessageDialog(janelaDisponiveis, "Nenhum equipamento disponível.");
            return;
        }

        JPanel painelDisponiveis = new JPanel(new GridLayout(0, 3, 10, 10));

        painelDisponiveis.add(new JLabel("CÓDIGO"));
        painelDisponiveis.add(new JLabel("DESCRIÇÃO"));
        painelDisponiveis.add(new JLabel("VALOR DIÁRIA"));

        // percorre o array e adiciona os equipamentos ao painel
        for (Equipamento eq : equipamentos) {
            painelDisponiveis.add(new JLabel(eq.getId()));
            painelDisponiveis.add(new JLabel(eq.getDescricao()));
            painelDisponiveis.add(new JLabel(String.valueOf(eq.getValorDiaria())));
        }

        janelaDisponiveis.add(painelDisponiveis);
        janelaDisponiveis.setVisible(true);
    }

    // método para janela para consultar o valor de locação de um equipamento por
    // dias
    public void formConsultarValorEquipamento() {
        JFrame janelaConsulta = new JFrame("Consultar Valor do Equipamento");
        janelaConsulta.setSize(600, 350);
        janelaConsulta.setLocationRelativeTo(null);

        JPanel painelConsulta = new JPanel(new GridLayout(6, 4, 10, 10));

        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        JTextField id = new JTextField(15);
        painelConsulta.add(new JLabel("CÓDIGO:"));
        painelConsulta.add(id);
        painelConsulta.add(new JLabel(""));

        painelConsulta.add(new JLabel(""));
        JTextField dias = new JTextField(15);
        painelConsulta.add(new JLabel("DIAS:"));
        painelConsulta.add(dias);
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
                // recupera os dados informados
                String idEquipamento = id.getText().trim();
                int qtdDias = Integer.parseInt(dias.getText());

                // consulta o valor do equipamento por polimorfismo
                Double valor = sistemaLocacao.valorEquipamento(idEquipamento, qtdDias);

                JOptionPane.showMessageDialog(janelaConsulta,
                        "Valor da locação: R$ " + String.format("%.2f", valor));

                // limpa os campos
                id.setText("");
                dias.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaConsulta,
                        "A quantidade de dias deve ser um número!");

            } catch (EntidadeNaoEncontradaException | IllegalArgumentException ex) {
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
}
