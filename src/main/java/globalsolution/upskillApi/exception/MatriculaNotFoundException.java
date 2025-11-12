package globalsolution.upskillApi.exception;

public class MatriculaNotFoundException extends ResourceNotFoundException {
    public MatriculaNotFoundException(Long id) {
        super("Matrícula não encontrada com id: " + id);
    }
}