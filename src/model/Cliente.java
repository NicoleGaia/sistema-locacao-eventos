package model;

public class Cliente {
    private String cpf;
    private String nome;
    private String telefone;
    private String email; //adicionado

    public Cliente(String cpf, String nome, String telefone, String email){
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email; //adicionado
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
    public String getEmail(){ //adicionado
        return this.email;
    }

    //toStrung é herdado implicitamente da class Object
    //sobrescrita do metodo toString:
    public String toString(){
        return "Nome: " + this.nome + " | CPF: " + this.cpf;
    }
}
