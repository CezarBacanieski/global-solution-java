package globalsolution.upskillApi.service;

import globalsolution.upskillApi.dto.UsuarioDTO;
import globalsolution.upskillApi.exception.UsuarioNotFoundException;
import globalsolution.upskillApi.model.Usuario;
import globalsolution.upskillApi.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public UsuarioDTO findById(Long id) {
        return usuarioRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
    }

    @Transactional
    public UsuarioDTO create(UsuarioDTO dto) {
        Usuario user = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .areaAtuacao(dto.getAreaAtuacao())
                .nivelCarreira(dto.getNivelCarreira())
                .dataCadastro(dto.getDataCadastro() != null ? dto.getDataCadastro() : LocalDate.now())
                .build();
        Usuario saved = usuarioRepository.save(user);
        return toDTO(saved);
    }

    @Transactional
    public UsuarioDTO update(Long id, UsuarioDTO dto) {
        Usuario user = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));
        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        user.setAreaAtuacao(dto.getAreaAtuacao());
        user.setNivelCarreira(dto.getNivelCarreira());
        // do not override dataCadastro if null
        if (dto.getDataCadastro() != null) user.setDataCadastro(dto.getDataCadastro());
        Usuario updated = usuarioRepository.save(user);
        return toDTO(updated);
    }

    public void delete(Long id) {
        if (!usuarioRepository.existsById(id)) throw new UsuarioNotFoundException(id);
        usuarioRepository.deleteById(id);
    }

    private UsuarioDTO toDTO(Usuario u) {
        return UsuarioDTO.builder()
                .id(u.getId())
                .nome(u.getNome())
                .email(u.getEmail())
                .areaAtuacao(u.getAreaAtuacao())
                .nivelCarreira(u.getNivelCarreira())
                .dataCadastro(u.getDataCadastro())
                .build();
    }
}

