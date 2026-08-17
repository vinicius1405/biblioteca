package service;

import exception.FuncionarioJaCriado;
import exception.LivroExistente;
import model.Funcionario;
import model.Livros;

import java.util.HashSet;
import java.util.Set;

public class AdminBiblioteca {
    private Set<Funcionario> funcionarios = new HashSet<>();
    private Set <Livros> livros = new HashSet<>();

    public void criarFuncionario(Funcionario funcionario) {
        if (funcionarios.contains(funcionario)) {
            throw new FuncionarioJaCriado("Erro: funcionário já existente");
        }
        funcionarios.add(funcionario);
        System.out.println("Funcionário criado com sucesso");
    }
    public void addlivro (Livros livro) {
        if(livros.contains(livro)) {
            throw new LivroExistente("Erro: Livro já existe na biblioteca");
        }
        livros.add(livro);
    }
}
