package model;

public class Cliente {
    private String cpf;
    private String nome;
    private String telefone;

    public Cliente(String cpf, String nome, String telefone){
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
    }

    //metodo get
    public String getCpf(){
        return this.cpf;
    }
    public String getNome(){
        return this.nome;
    }
    public String getTelefone(){
        return this.telefone;
    }

    //toStrung é herdado implicitamente da class Object
    //sobrescrita do metodo toString:
    public String toString(){
        return "Nome: " + this.nome + " | CPF: " + this.cpf;
    }
}
