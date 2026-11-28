package ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import java.awt.GridLayout;

import java.util.ArrayList;

import model.Cliente;

import service.SistemaLocacao;

public class TelaClientes {
    private final SistemaLocacao sistemaLocacao; // mantém a referência

    //construtor que recebe instância da Main
    public TelaClientes(SistemaLocacao sistemaLocacao) {
        this.sistemaLocacao = sistemaLocacao;
        janelaClientes();
    }

    // método para criar a janela de clientes
    public void janelaClientes() {
        JFrame janelaClientes = new JFrame("Clientes");
        janelaClientes.setSize(600, 400);
        janelaClientes.setLocationRelativeTo(null);

        JPanel painelClientes = new JPanel(new GridLayout(5, 3, 10, 10));

        painelClientes.add(new JLabel(""));
        painelClientes.add(new JLabel(""));
        painelClientes.add(new JLabel(""));

        painelClientes.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar Cliente");
        painelClientes.add(cadastrar);
        cadastrar.addActionListener(e -> {
            formCadastrarCliente();
        }); // método para abrir o form de cadastro
        painelClientes.add(new JLabel(""));

        painelClientes.add(new JLabel(""));
        painelClientes.add(new JLabel(""));
        painelClientes.add(new JLabel(""));

        painelClientes.add(new JLabel(""));
        JButton consultar = new JButton("Consultar Clientes");
        painelClientes.add(consultar);
        consultar.addActionListener(e -> {
            consultarClientes();
        });
        painelClientes.add(new JLabel(""));

        painelClientes.add(new JLabel(""));
        painelClientes.add(new JLabel(""));
        painelClientes.add(new JLabel(""));


        janelaClientes.add(painelClientes);

        janelaClientes.setVisible(true);
    }

    //método para janela de cadastro do cliente
    public void formCadastrarCliente() {
        JFrame janelaCadastroCliente = new JFrame("Cadastro de Clientes");
        janelaCadastroCliente.setSize(600, 400);
        janelaCadastroCliente.setLocationRelativeTo(null);

        JPanel painelCadastroCliente = new JPanel(new GridLayout(7, 4, 10, 10));

        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));

        painelCadastroCliente.add(new JLabel(""));
        JTextField nome = new JTextField(15);
        painelCadastroCliente.add(new JLabel("NOME:"));
        painelCadastroCliente.add(nome);
        painelCadastroCliente.add(new JLabel(""));

        painelCadastroCliente.add(new JLabel(""));
        JTextField cpf = new JTextField(15);
        painelCadastroCliente.add(new JLabel("CPF:"));
        painelCadastroCliente.add(cpf);
        painelCadastroCliente.add(new JLabel(""));

        painelCadastroCliente.add(new JLabel(""));
        JTextField telefone = new JTextField(15);
        painelCadastroCliente.add(new JLabel("TELEFONE:"));
        painelCadastroCliente.add(telefone);
        painelCadastroCliente.add(new JLabel(""));

        painelCadastroCliente.add(new JLabel(""));
        JTextField email = new JTextField(15);
        painelCadastroCliente.add(new JLabel("E-MAIL:"));
        painelCadastroCliente.add(email);
        painelCadastroCliente.add(new JLabel(""));

        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));
        JButton cadastrar = new JButton("Cadastrar Cliente");
        painelCadastroCliente.add(cadastrar);
        cadastrar.addActionListener(e -> {
            //recupera os dados inseridos
            String nomeCliente = nome.getText();
            String cpfCliente = cpf.getText();
            String telefoneCliente = telefone.getText();
            String emailCliente = email.getText();

            try {
                Cliente cliente = new Cliente(cpfCliente, nomeCliente, telefoneCliente, emailCliente);

                sistemaLocacao.cadastrarCliente(cliente);

                JOptionPane.showMessageDialog(janelaCadastroCliente, "Cliente cadastrado com sucesso!");

                //limpa os campos
                nome.setText("");
                cpf.setText("");
                telefone.setText("");
                email.setText("");

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(janelaCadastroCliente, ex.getMessage()); //erros de validação
            }
        });
        painelCadastroCliente.add(new JLabel(""));

        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));
        painelCadastroCliente.add(new JLabel(""));

        janelaCadastroCliente.add(painelCadastroCliente);

        janelaCadastroCliente.setVisible(true);
    }

    public void consultarClientes() {
        JFrame janelaConsultarClientes = new JFrame("Consultar Clientes");
        janelaConsultarClientes.setSize(600, 400);
        janelaConsultarClientes.setLocationRelativeTo(null);

        JPanel painelConsultarCliente = new JPanel(new GridLayout(0, 4, 10, 10)); // 0 - linhas variáveis

        //recupera clientes cadastrados
        ArrayList<Cliente> clientes = sistemaLocacao.listaClientes();

        painelConsultarCliente.add(new JLabel("NOME"));
        painelConsultarCliente.add(new JLabel("CPF"));
        painelConsultarCliente.add(new JLabel("TELEFONE"));
        painelConsultarCliente.add(new JLabel("E-MAIL"));

        if (clientes.isEmpty()) {
            JOptionPane.showMessageDialog(janelaConsultarClientes, "Nenhum cliente cadastrado.");
            return;
        }

        // percorre e adiciniona ao painel
        for (Cliente c : clientes) {
            painelConsultarCliente.add(new JLabel(c.getNome()));
            painelConsultarCliente.add(new JLabel(c.getCpf()));
            painelConsultarCliente.add(new JLabel(c.getTelefone()));
            painelConsultarCliente.add(new JLabel(c.getEmail()));
        }

        janelaConsultarClientes.add(painelConsultarCliente);

        janelaConsultarClientes.setVisible(true);

    }
}
