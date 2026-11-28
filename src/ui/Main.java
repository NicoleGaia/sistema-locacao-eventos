package ui;

import javax.swing.JFrame;
import javax.swing.JPanel;

import model.Cliente;
import model.EquipamentoIluminacao;
import model.EquipamentoProjecao;
import model.EquipamentoSom;

import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.GridLayout;
import java.util.ArrayList;

import service.SistemaLocacao;

// Checklist de implementação GUI

// ESTRUTURA PRINCIPAL
// [x] main(String[] args) - Criar o método main().
// [x] Instanciar SistemaLocacao.
// [x] Criar a janela principal com JFrame.
// [x] Organizar a interface com JPanel e layouts.
// [x] Criar os botões de navegação.

// CLIENTES
// [x] criarFormularioCadastroClientes() - Criar formulário de cadastro de clientes.
// [x] conectarCadastroClientes() - Conectar o cadastro ao SistemaLocacao.
// [x] consultarClientes() - Implementar consulta/listagem de clientes.

// EQUIPAMENTOS
// [x] criarFormularioCadastroEquipamentos() - Criar formulários de cadastro de equipamentos.
// [x] cadastrarEquipamentosPorTipo() - Permitir cadastrar Som, Iluminação e Projeção.
// [x] listarEquipamentos() - Implementar listagem de equipamentos.
// [x] buscarEquipamentoPorCodigo() - Implementar consulta por código.
// [x] listarEquipamentosDisponiveis() - Implementar listagem de equipamentos disponíveis.
// [x] consultarValorIndividualEquipamento() - Implementar consulta do valor individual.

// LOCAÇÕES
// [x] criarFormularioLocacao() - Criar formulário para registrar locações.
// [x] informarDadosLocacao() - Permitir informar cliente, equipamentos e dias.
// [x] buscarLocacaoPorId() - Implementar consulta de locação pelo ID.
// [x] listarLocacoesAtivas() - Implementar listagem de locações ativas.
// [x] consultarHistoricoLocacoesPorCliente() - Implementar histórico de locações por cliente.
// [x] exibirDetalhesLocacao() - Exibir detalhes da locação e valores individuais.
// [x] exibirValorTotalLocacao() - Exibir valor total da locação.
// [x] devolverEquipamentos() - Implementar devolução dos equipamentos.
// [x] exibirAdicionalAtrasoEValorFinal() - Exibir adicional por atraso e total final.

// VALIDAÇÕES E TESTES
// [x] tratarExcecoesSistemaLocacao() - Implementar tratamento das exceções utilizadas pela interface.
// [x] exibirMensagensErroEConfirmacao() - Implementar mensagens nas funcionalidades.
// [x] Testar cadastros e consultas.
// [x] Testar locações, disponibilidade e duplicidade.
// [x] Testar devoluções com e sem atraso.

public class Main {

    // instância do Sistema de Locação para compartilhamento
    private final SistemaLocacao sistemaLocacao = new SistemaLocacao(); // private para restrição de acesso e final para
                                                                        // impedir a reatribuição da referência

    // janela principal com painel
    private final JFrame janela = new JFrame("Sistema de Locação de Equipamentos para Eventos");
    private final JPanel painel = new JPanel(new GridLayout(7, 3, 10, 10)); // grid do painel em 5 linhas e 3 colunas
    private final JButton clientes = new JButton("Clientes");
    private final JButton equipamentos = new JButton("Equipamentos");
    private final JButton locacoes = new JButton("Locações");

    // costrutor da janela principal
    public Main() {

        janela.setSize(800, 600); // tamanho da janela
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        carregarDadosTeste();

        // preenchimento do grid, linha -> coluna
        painel.add(new JLabel("")); // preenche com espaço em branco
        painel.add(new JLabel(""));
        painel.add(new JLabel(""));

        painel.add(new JLabel(""));
        painel.add(clientes);
        clientes.addActionListener(e -> new TelaClientes(sistemaLocacao)); // cria a tela de clientes e compartilha a
                                                                           // instância
        painel.add(new JLabel(""));

        painel.add(new JLabel(""));
        painel.add(new JLabel(""));
        painel.add(new JLabel(""));

        painel.add(new JLabel(""));
        painel.add(equipamentos);
        equipamentos.addActionListener(e -> new TelaEquipamentos(sistemaLocacao));// cria a tela de equipamentos e
                                                                                  // compartilha a instância
        painel.add(new JLabel(""));

        painel.add(new JLabel(""));
        painel.add(new JLabel(""));
        painel.add(new JLabel(""));

        painel.add(new JLabel(""));
        painel.add(locacoes);
        locacoes.addActionListener(e -> new TelaLocacoes(sistemaLocacao)); // cria a tela de locações e compartilha a
                                                                           // instância
        painel.add(new JLabel(""));

        painel.add(new JLabel(""));
        painel.add(new JLabel(""));
        painel.add(new JLabel(""));

        janela.add(painel); // adiciona o painel a janela

        janela.setVisible(true); // exibe a janela

    }

    // carga inicial de dados para testar a interface
    private void carregarDadosTeste() {

        // clientes
        sistemaLocacao.cadastrarCliente(
                new Cliente("12345678900", "João Silva", "34999990001", "joao@email.com"));
        sistemaLocacao.cadastrarCliente(
                new Cliente("98765432100", "Maria Souza", "34999990002", "maria@email.com"));
        sistemaLocacao.cadastrarCliente(
                new Cliente("11122233344", "Carlos Oliveira", "34999990003", "carlos@email.com"));

        // equipamentos de som
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoSom("SOM01", "Caixa de som", 100.0, 500, 2));
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoSom("SOM02", "Mesa de som", 150.0, 800, 8));
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoSom("SOM03", "Sistema de som", 250.0, 2000, 16));

        // equipamentos de iluminação
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoIluminacao("ILU01", "Painel LED", 80.0, "LED", 150));
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoIluminacao("ILU02", "Refletor de palco", 60.0, "Refletor", 300));
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoIluminacao("ILU03", "Laser para eventos", 120.0, "Laser", 500));

        // equipamentos de projeção
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoProjecao("PRO01", "Projetor básico", 90.0, "HD", 2000));
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoProjecao("PRO02", "Projetor multimídia", 150.0, "Full HD", 3500));
        sistemaLocacao.cadastrarEquipamento(
                new EquipamentoProjecao("PRO03", "Projetor profissional", 300.0, "4K", 5000));

        try {
            // locação 1: João - ativa
            ArrayList<String> equipamentosJoao = new ArrayList<>();
            equipamentosJoao.add("SOM01");
            equipamentosJoao.add("ILU01");
            sistemaLocacao.cadastrarLocacao(
                    "12345678900", 3, equipamentosJoao);

            // locação 2: Maria - ativa
            ArrayList<String> equipamentosMaria = new ArrayList<>();
            equipamentosMaria.add("PRO02");
            equipamentosMaria.add("SOM03");
            sistemaLocacao.cadastrarLocacao(
                    "98765432100", 5, equipamentosMaria);

            // locação 3: Carlos - encerrada
            ArrayList<String> equipamentosCarlos = new ArrayList<>();
            equipamentosCarlos.add("ILU03");
            equipamentosCarlos.add("PRO01");
            sistemaLocacao.cadastrarLocacao(
                    "11122233344", 2, equipamentosCarlos);
            sistemaLocacao.encerrarLocacao("LOC003", 3);

        } catch (Exception ex) {
            System.out.println("Erro ao carregar locações de teste: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}

// 
// 
// 
// 
// 
// 
// 
// 
// 
// 