package globalsolution.upskillApi.exception;

public class TrilhaNotFoundException extends ResourceNotFoundException {
    public TrilhaNotFoundException(Long id) {
        super("Trilha não encontrada com id: " + id);
    }
}

