//modelagem do domínio
package model;

//"O cálculo deverá ser implementado utilizando polimorfismo,
// de forma que os diferentes tipos de equipamentos possam ser tratados de maneira uniforme,
// sem a necessidade de verificar explicitamente a categoria de cada equipamento" => Por isso
//a classe é Abstrata (um "molde", ñ faz instanciação direta)

public abstract class Equipamento {
    private String id;
    private String descricao;
    private Double valorDiaria;
    private boolean disponivel;

    // construtor
    public Equipamento(String id, String descricao, Double valorDiaria) {
        this.id = id;
        this.descricao = descricao;
        setValorDiaria(valorDiaria); // usa setter p/ aplicar a validação de valor >0
        disponivel = true; // ñ é passado como parÂmetro pq já tem regra dizendo que inicia true
    }

    // metodo abstrato de cálculo -> o corpo do metodo depende da classe filha
    public abstract Double calcularDiaria(int quantidadeDias);

    // metodos get(retorna) e set(modifica com "autorização")
    public String getId() {
        return this.id;
    }

    public String getDescricao() { // adicionado
        return this.descricao;
    }

    public Double getValorDiaria() {
        return this.valorDiaria;
    }

    public boolean getDisponivel() {
        return this.disponivel;
    }

    //valida valor da diária => não nulo e positivo
    public void setValorDiaria(Double valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("Valor Inválido: valor da diária deve ser maior que zero!");
        }
        this.valorDiaria = valor;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
