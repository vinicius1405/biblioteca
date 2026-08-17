package service;

import exception.AutorNaoEncontrado;
import exception.EmailInvalido;

import model.Funcionario;
import model.Livros;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AdminBiblioteca {
    private Set<Funcionario> funcionarios = new HashSet<>();
    private Map<String, Set<Livros>> livrosPorAutor = new HashMap<>();

    public Set<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public Set<Livros> getLivros() {
        return livros;
    }

    public void criarFuncionario(Funcionario funcionario) {
        if (!funcionario.getEmail().contains("@") || !funcionario.getEmail().contains("biblioteca")){
            throw new EmailInvalido("E-mail invalido");
        }
        funcionarios.add(funcionario);
    }
    public void addLivro(Livros livro) {
        livrosPorAutor.computeIfAbsent(livro.getAutor(), k -> new HashSet<>()).add(livro);
    }

    public void verLivrosPorAutor(String autor) {
        if (!livrosPorAutor.containsKey(autor) || livrosPorAutor == null) {
            throw new AutorNaoEncontrado("Autor nao encontrado");
        }
        for (Livros livro : livrosPorAutor.get(autor)) {
            System.out.println(autor + " - " + livro.getTitulo());
        }

    }

}
