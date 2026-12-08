package model;

public class EquipamentoIluminacao extends Equipamento {
    private String tipoIluminacao;
    private int potencia;

    // construtor com os atributos da superclasse + dessa subclasse
    public EquipamentoIluminacao(String id, String descricao, Double valorDiaria, String tipoIluminacao, int potencia) {
        super(id, descricao, valorDiaria);

        // adicionado
        // remove espaços antes e depois
        if (tipoIluminacao != null) {
            tipoIluminacao = tipoIluminacao.trim();
        }

        // verifica se o tipo é permitido de acordo com a regra de negócio
        if (tipoIluminacao == null ||
                (!tipoIluminacao.equalsIgnoreCase("LED") &&
                        !tipoIluminacao.equalsIgnoreCase("Refletor") &&
                        !tipoIluminacao.equalsIgnoreCase("Laser"))) {
            throw new IllegalArgumentException(
                    "Tipos de iluminação permitidos: LED, Refletor ou Laser.");
        }

        this.tipoIluminacao = tipoIluminacao;
        this.potencia = potencia;
    }

    // metodo abstrato modificado por essa subclasse
    public Double calcularDiaria(int qtdDias) {
        return getValorDiaria() * qtdDias * 1.1; // valorDiaria * qtd + 10%
    }

    // metodos get
    public String getTipoIluminacao() {
        return this.tipoIluminacao;
    }

    public int getPotencia() {
        return this.potencia;
    }
}
