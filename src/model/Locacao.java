package model;

import java.util.ArrayList;

public class Locacao{
    private Cliente cliente;
    private ArrayList<Equipamento> equipamentos = new ArrayList<>();
    private int qtdDias;
    private boolean ativa;

    //construtor
    public Locacao(Cliente cliente, int qtdDias){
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
            valorTotal += eq.calcularDiaria(this.qtdDias);
        }
        return valorTotal;
    }

    //metodos get e set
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

    //metodo para encerrar Locacao
    public void encerrarLocacao(){
        this.ativa = false; //atualiza o status daquela locacao
        //percorre a lista e volta cada equipamento disponivel
        for(Equipamento eq : equipamentos){
            eq.setDisponivel(true);
        }
    }
}
