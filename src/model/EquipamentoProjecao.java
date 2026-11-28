package model;

public class EquipamentoProjecao extends Equipamento {
    private String resolucao;
    private int luminosidade;

    // contrutor da subclasse tem seus próprio atributos + os da superclasse
    public EquipamentoProjecao(String id, String descricao, Double valorDiaria, String resolucao, int luminosidade) {
        super(id, descricao, valorDiaria);

        // adicionado
        // remove espaços antes e depois
        if (resolucao != null) {
            resolucao = resolucao.trim();
        }

        // verifica se o tipo é permitido
        if (resolucao == null ||
                (!resolucao.equalsIgnoreCase("HD") &&
                        !resolucao.equalsIgnoreCase("Full HD") &&
                        !resolucao.equalsIgnoreCase("4K"))) {
            throw new IllegalArgumentException("Resoluções permitidas: HD, Full HD ou 4K.");
        }

        this.resolucao = resolucao;
        this.luminosidade = luminosidade;
    }

    // SOBRESCRITA: metodo abstrato modificado por essa subclasse (conceito de
    // polimorfismo)
    public Double calcularDiaria(int qtdDias) {
        if (qtdDias >= 5) {
            return getValorDiaria() * qtdDias * 0.9; // valorDiaria * qtdDias - 10%
        }
        return getValorDiaria() * qtdDias;
    }

    // metodo get
    public String getResolucao() {
        return this.resolucao;
    }

    public int getLuminosidade() {
        return this.luminosidade;
    }
}
