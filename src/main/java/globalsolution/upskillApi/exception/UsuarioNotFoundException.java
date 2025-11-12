package globalsolution.upskillApi.exception;

public class UsuarioNotFoundException extends ResourceNotFoundException {
    public UsuarioNotFoundException(Long id) {
        super("Usuario não encontrado com id: " + id);
    }
}

