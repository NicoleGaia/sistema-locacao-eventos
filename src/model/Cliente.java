package model;

public class Cliente {
    private String cpf;
    private String nome;
    private String telefone;
    private String email;

    public Cliente(String cpf, String nome, String telefone, String email) {

        // valida os campos obrigatórios
        // trim().isEmpty() evita strings vazias ou formadas apenas por espaços em branco
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("NOME é obrigatório.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("TELEFONE é obrigatório.");
        }

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("E-MAIL é obrigatório.");
        }

        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // metodo get
    public String getCpf() {
        return this.cpf;
    }

    public String getNome() {
        return this.nome;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public String getEmail() { // adicionado
        return this.email;
    }

    // toStrung é herdado implicitamente da class Object
    // sobrescrita do metodo toString:
    public String toString() {
        return "Nome: " + this.nome + " | CPF: " + this.cpf;
    }
}
