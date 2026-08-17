package model;

import java.util.Objects;

public class Funcionario {
    private String id;
    private String nome;
    private String email;
    private String senha;

    public Funcionario(String id,  String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    public String getId() {
        return id;
    }
    public String getEmail(){
        return email;
    }
    @Override
    public String toString() {
        return "Funcionário: " + id + " - " + nome;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(id, that.id) && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }


}
