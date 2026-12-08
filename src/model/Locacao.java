package model;

import java.util.ArrayList;

public class Locacao{
    private String id;
    private Cliente cliente;
    private ArrayList<Equipamento> equipamentos = new ArrayList<>(); //equipamentos de cada aluguel
    private int qtdDias;
    private boolean ativa;
    private double valorMulta = 0.0; //adicionado para armazenar o valor da multa

    //construtor
    public Locacao(String id, Cliente cliente, int qtdDias){
        this.id = id;
        this.cliente = cliente;
        this.qtdDias = qtdDias;
        this.ativa = true;
    }

    //metodo que adiciona equipamento na lista de Locacao e o coloca como indisponivel
    public void addEquipamentos(Equipamento eq){
        equipamentos.add(eq); //add o eq na lista
        eq.setDisponivel(false); //esse eq se torna indisponivel
    }

    //calcula o valor total da locacao, calculado o valor por equipamento e somando
    public Double calcularTotal(){
        Double valorTotal = 0.0;
        for(Equipamento eq : equipamentos){
            valorTotal += eq.calcularDiaria(this.qtdDias); //aqui ligaçaõ dinamica: o metodo é calc corretamente de acordo com o tipo de equipamento
        }
        return valorTotal;
    }

    //metodos get e set para que service e ui consulte os dados encapsulados na classe
    public String getId() { //adicionado
        return id;
    }

    public Cliente getCliente(){
        return cliente;
    }
    public int getQtdDias(){
        return qtdDias;
    }
    public boolean getAtiva(){
        return ativa;
    }
    public ArrayList<Equipamento> getEquipamentos() {
        return equipamentos;
    }

    public double getValorMulta() { //adicionado
        return valorMulta;
    }

    //metodo para encerrar Locacao
    public void encerrarLocacao(){
        this.ativa = false; //atualiza o status daquela locacao
        //percorre a lista e volta cada equipamento disponivel
        for(Equipamento eq : equipamentos){
            eq.setDisponivel(true);
        }
    }

    //metodo para calcular a multa
    public double calcularMulta(int diasUso) { //adicioando
        if(diasUso <= 0) {
            throw new IllegalArgumentException("Dias de uso tem que ser maior que 0");
        }

        int diasAtraso = diasUso - qtdDias;

        if (diasAtraso > 0) {
            double valorMedioDiaria = calcularTotal() / qtdDias; //valor médio pq cada tipo de eq. tem sua regra de diária
            double valorAtraso = valorMedioDiaria * diasAtraso;
            double valorMulta = valorAtraso * 1.30;

            this.valorMulta = valorMulta;
            return valorMulta;
        }

        this.valorMulta = 0.0;
        return 0.0;
    }
}
