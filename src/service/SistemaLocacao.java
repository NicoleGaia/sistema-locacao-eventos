package service;

import java.util.ArrayList;

import model.Cliente;
import model.Equipamento;
import model.Locacao;

import exception.EntidadeNaoEncontradaException;
import exception.EquipamentoDuplicadoException;
import exception.EquipamentoIndisponivelException;

/*regras de negócios do sist.:
    1 Registrar uma locação para determinado cliente,contendo um ou mais equipamentos e a quantidade de dias. (ArrayList);
    2 impedir a locação de equipamentos que já estejam alugados;
    3 impedir a inclusão duplicada de um mesmo equipamento na mesma locação;
    4 Calcular o valor individual de cada equipamento e o valor total da locação;
    5 Registrar a devolução dos equipamentos, tornando-os novamente disponíveis e calculando multa se houver atraso;
    6 Manter o histórico das locações realizadas
 */
public class SistemaLocacao {
    private ArrayList<Cliente> clientes = new ArrayList<>(); // clientes cadastrados
    private ArrayList<Equipamento> equipamentos = new ArrayList<>(); //equipamentos cadastrados
    private ArrayList<Locacao> locacoes = new ArrayList<>(); //historico de locações

    // Checklist de implementação
    // CLIENTES
    // [x] cadastrarCliente(Cliente cliente) - Cadastrar um cliente.
    // [x] listaClientes() - Retornar os clientes cadastrados.
    // EQUIPAMENTOS
    // [x] buscarEquipamento(String id) - Consultar um equipamento pelo código.
    // [x] listarEquipamentosDisponiveis() - Retornar somente equipamentos disponíveis.
    // [x] cadastrarEquipamento(Equipamento equipamento) - Cadastrar um equipamento.
    // [x] listaEquipamentos() - Retornar os equipamentos cadastrados.
    // [x] valorEquipamento(String id, int qtdDias) - Calcular o valor de um equipamento.
    // [x] verificaListaEquipamentos(ArrayList<String> idsEq) - Verificar a disponibilidade dos equipamentos.
    // LOCAÇÕES
    // [x] historicoCliente(String cpf) - Consultar todas as locações de determinado cliente, inclusive encerradas.
    // [x] cadastrarLocacao(String cpf, int qtdDias, ArrayList<String> idsEq) - Cadastrar uma locação.
    // [x] buscarLocacao(String id) - Buscar uma locação pelo ID.
    // [x] locacoesAtivas() - Retornar as locações ativas.
    // [x] valorLocacao(String id) - Calcular o valor de uma locação.
    // [x] encerrarLocacao(String id, int diasUso) - Encerrar uma locação e calcular a multa.
    // [ ] Exibir detalhes da locação na GUI: cliente, equipamentos, valores individuais e valor total.

    // CLIENTES
    //método para cadastrar um cliente na lista
    public void cadastrarCliente(Cliente cliente){
        if (cliente == null || cliente.getCpf() == null || cliente.getCpf().isBlank()) {
            throw new IllegalArgumentException("Cliente não informado!");
        }

        for (Cliente c : clientes) {
            if (c.getCpf().equals(cliente.getCpf())) {
                throw new IllegalArgumentException("Cliente repetido!");
            }
        }

        clientes.add(cliente);
    }

    public ArrayList<Cliente> listaClientes() {
        return clientes;
    }

    // EQUIPAMENTOS
    //método para cadastrar um equipamento na lista
    public void cadastrarEquipamento(Equipamento equipamento) {
        if (equipamento == null || equipamento.getId() == null || equipamento.getId().isBlank()) {
            throw new IllegalArgumentException("Equipamento não informado!");
        }

        for (Equipamento eq : equipamentos) {
            if (eq.getId().equals(equipamento.getId())) {
                throw new IllegalArgumentException("Equipamento repetido!");
            }
        }
        equipamentos.add(equipamento);
    }

    public ArrayList<Equipamento> listaEquipamentos() {
        return equipamentos;
    }

    // método para buscar um equipamento pelo ID
    public Equipamento buscarEquipamento(String id) throws EntidadeNaoEncontradaException {
        
        for (Equipamento eq : equipamentos) {
            if (eq.getId().equals(id)) {
                return eq;
            }
        }

        throw new EntidadeNaoEncontradaException("Equipamento não foi encontrada!");
    }

    public ArrayList<Equipamento> listarEquipamentosDisponiveis() {

        ArrayList<Equipamento> equipamentosDisponiveis = new ArrayList<>();

        for (Equipamento eq : equipamentos) {
            if (eq.getDisponivel() == true) {
                equipamentosDisponiveis.add(eq);
            }
        }

        return equipamentosDisponiveis;
    }

    //metodo para calcular o valor do equipamento
    public Double valorEquipamento(String id, int qtdDias) throws EntidadeNaoEncontradaException {
        if (qtdDias <= 0) {
            throw new IllegalArgumentException("Quantidade de dias tem que ser maior que zero!");
        }

        for (Equipamento eq : equipamentos) {
            if (eq.getId().equals(id)) {
                return eq.calcularDiaria(qtdDias);
            }
        }

        throw new EntidadeNaoEncontradaException("Equipamento não foi encontrado!");
    }

    // LOCAÇÕES
    //método para cadastrar um locação na lista
    public void cadastrarLocacao(String cpf, int qtdDias, ArrayList<String> idsEq) throws EntidadeNaoEncontradaException, EquipamentoIndisponivelException, EquipamentoDuplicadoException {
        
        //validações
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF não informado!");
        }

        if (qtdDias <= 0) {
            throw new IllegalArgumentException("Quantidade de dias tem que ser maior que zero!");
        }

        if (idsEq == null || idsEq.isEmpty()) {
            throw new IllegalArgumentException("É preciso conter 1 equipamento!");
        }

        //gerar o id da locação
        String id = String.format("LOC%03d", locacoes.size() +1);

        //busca o cliente no cadastro
        Cliente cliente = null;
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                cliente = c;
            }
        }
        if (cliente == null) {
            throw new EntidadeNaoEncontradaException("Cliente não cadastrado!");
        }

        Locacao locacao = new Locacao(id, cliente, qtdDias);

        //verifica os equipamentos da lista que estão disponíveis
        ArrayList<Equipamento> equipamentosDisponiveis = verificaListaEquipamentos(idsEq);
        for (Equipamento eq : equipamentosDisponiveis) {
            locacao.addEquipamentos(eq);
        }

        locacoes.add(locacao);
    }

    //método para verficiar a lista de equipamentos disponíveis
    private ArrayList<Equipamento> verificaListaEquipamentos(ArrayList<String> idsEq) throws EntidadeNaoEncontradaException, EquipamentoIndisponivelException, EquipamentoDuplicadoException {

        ArrayList<Equipamento> equipamentosDisponiveis = new ArrayList<>();

        for (String id : idsEq) {
            boolean encontrado = false;

            for (Equipamento eq : equipamentos) {
                if (eq.getId().equals(id)) {
                    encontrado = true;

                    if (eq.getDisponivel() != true) {
                        throw new EquipamentoIndisponivelException("Equipamento: " + eq.getId() + "não está disponível!");
                    } else if (equipamentosDisponiveis.contains(eq)) {
                        throw new EquipamentoDuplicadoException("Equipamento: " + eq.getId() + "está duplicado!");
                    }
                    
                    equipamentosDisponiveis.add(eq);
                    break;
                    
                }
            }

            if (encontrado != true) {
                throw new EntidadeNaoEncontradaException("Equipamento não cadastrado!");
            }
            
        }

        return equipamentosDisponiveis;
    }

    // método para buscar uma locação pelo ID
    public Locacao buscarLocacao(String id) throws EntidadeNaoEncontradaException {
        for (Locacao l : locacoes) {
            if (l.getId().equals(id)) {
                return l;
            }
        }

        throw new EntidadeNaoEncontradaException("Locação não foi encontrada!");
    }

    public ArrayList<Locacao> locacoesAtivas() {

        ArrayList<Locacao> locacoesAtivas = new ArrayList<>();

        for (Locacao l : locacoes) {
            if (l.getAtiva() == true) {
                locacoesAtivas.add(l);
            }
        }

        return locacoesAtivas;
    }

    public ArrayList<Locacao> historicoCliente(String cpf) {

        ArrayList<Locacao> historicoCliente = new ArrayList<>();

        for (Locacao l : locacoes) {
            if (l.getCliente().getCpf().equals(cpf)) {
                historicoCliente.add(l);
            }
        }

        return historicoCliente;
    }

    //metodo para calcular o valor da locação
    public Double valorLocacao(String id) throws EntidadeNaoEncontradaException {
        Locacao locacao = buscarLocacao(id);
        return locacao.calcularTotal();
    }

    public double encerrarLocacao(String id, int diasUso) throws EntidadeNaoEncontradaException {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identificação da Locação não informada!");
        }

        if (diasUso <= 0) {
            throw new IllegalArgumentException("Dias de uso tem que ser maior que 0!");
        }

        Locacao l = buscarLocacao(id);

        if (!l.getAtiva()) {
            throw new IllegalStateException("A locação já foi encerrada!");
        }

        double valorMulta = l.calcularMulta(diasUso);
        
        l.encerrarLocacao();

        return valorMulta;
    }

}

