package ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.GridLayout;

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
// [ ] consultarValorIndividualEquipamento() - Implementar consulta do valor individual.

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
// [ ] testarCadastrosEConsultas() - Testar cadastros e consultas.
// [ ] testarLocacoesDisponibilidadeEDuplicidade() - Testar locações, disponibilidade e duplicidade.
// [ ] testarDevolucoesComESemAtraso() - Testar devoluções com e sem atraso.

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

    public static void main(String[] args) {
        new Main();
    }
}
