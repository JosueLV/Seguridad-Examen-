package pe.edu.upeu.msreservas.errors;

public class ReservasNotFoundException extends RuntimeException {
    public ReservasNotFoundException(String message) {
        super(message);
    }
}
