package exception;

public class LivroExistente extends RuntimeException {
    public LivroExistente(String message) {
        super(message);
    }
}
