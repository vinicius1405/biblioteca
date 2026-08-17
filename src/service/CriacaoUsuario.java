package service;

import exception.EmailInvalido;
import exception.UsuarioCriado;
import model.Usuario;

import java.util.HashSet;
import java.util.Set;

public class CriacaoUsuario {
    private Set<Usuario> usuarios =  new HashSet<>();

    public void criarUsuario(Usuario usuario) {
        if (!usuario.getEmail().contains("@")){
            throw new EmailInvalido("E-mail invalido");
        }
        if (usuarios.contains(usuario)) {
            throw new UsuarioCriado("Funcionário já existente");
        }
        usuarios.add(usuario);
        System.out.println("Usuário criado com sucesso!");
    }
}
