package exception;

public class UsuarioCriado extends RuntimeException {
    public UsuarioCriado(String message) {
        super(message);
    }
}
