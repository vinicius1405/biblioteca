package exception;

public class FuncionarioJaCriado extends RuntimeException {
    public FuncionarioJaCriado(String message) {
        super(message);
    }
}
