package model;

public class EquipamentoSom extends Equipamento{
    private int potencia;
    private int qtdAudio;


    //construtor: atributos superclasse + atributos EquipamentoSom
    public EquipamentoSom(String id, String descricao, Double valorDiaria, int potencia, int qtdAudio){
        super(id, descricao, valorDiaria);
        this.potencia = potencia;
        this.qtdAudio = qtdAudio;
    }

    //metodo abstrato modificado por essa subclasse
    public Double calcularDiaria(int qtdDias){
        return getValorDiaria() * qtdDias;
    }

    //metodos get
    public int getPotencia(){
        return this.potencia;
    }
    public int getQtdAudio(){
        return this.qtdAudio;
    }
}
