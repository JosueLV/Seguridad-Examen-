package pe.edu.upeu.msprogramacion.errors;

public class ProgramacionNotFoundException extends RuntimeException  {

    public ProgramacionNotFoundException(Long id) {
        super("No existe la programacion con el id: " + id);
    }
}
