package globalsolution.upskillApi.service;

import globalsolution.upskillApi.dto.MatriculaDTO;
import globalsolution.upskillApi.exception.MatriculaNotFoundException;
import globalsolution.upskillApi.exception.TrilhaNotFoundException;
import globalsolution.upskillApi.exception.UsuarioNotFoundException;
import globalsolution.upskillApi.model.Matricula;
import globalsolution.upskillApi.model.StatusMatricula;
import globalsolution.upskillApi.model.Trilha;
import globalsolution.upskillApi.model.Usuario;
import globalsolution.upskillApi.repository.MatriculaRepository;
import globalsolution.upskillApi.repository.TrilhaRepository;
import globalsolution.upskillApi.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final TrilhaRepository trilhaRepository;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            UsuarioRepository usuarioRepository,
                            TrilhaRepository trilhaRepository) {
        this.matriculaRepository = matriculaRepository;
        this.usuarioRepository = usuarioRepository;
        this.trilhaRepository = trilhaRepository;
    }

    public List<MatriculaDTO> findAll() {
        return matriculaRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public MatriculaDTO findById(Long id) {
        return matriculaRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new MatriculaNotFoundException(id));
    }

    public List<MatriculaDTO> findByUsuarioId(Long usuarioId) {
        return matriculaRepository.findByUsuarioId(usuarioId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<MatriculaDTO> findByTrilhaId(Long trilhaId) {
        return matriculaRepository.findByTrilhaId(trilhaId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<MatriculaDTO> findByStatus(StatusMatricula status) {
        return matriculaRepository.findByStatus(status).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public MatriculaDTO create(MatriculaDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new UsuarioNotFoundException(dto.getUsuarioId()));

        Trilha trilha = trilhaRepository.findById(dto.getTrilhaId())
                .orElseThrow(() -> new TrilhaNotFoundException(dto.getTrilhaId()));

        Matricula matricula = Matricula.builder()
                .usuario(usuario)
                .trilha(trilha)
                .dataInscricao(dto.getDataInscricao() != null ? dto.getDataInscricao() : LocalDate.now())
                .status(dto.getStatus() != null ? dto.getStatus() : StatusMatricula.ATIVA)
                .build();

        Matricula saved = matriculaRepository.save(matricula);
        return toDTO(saved);
    }

    @Transactional
    public MatriculaDTO update(Long id, MatriculaDTO dto) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new MatriculaNotFoundException(id));

        if (dto.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                    .orElseThrow(() -> new UsuarioNotFoundException(dto.getUsuarioId()));
            matricula.setUsuario(usuario);
        }

        if (dto.getTrilhaId() != null) {
            Trilha trilha = trilhaRepository.findById(dto.getTrilhaId())
                    .orElseThrow(() -> new TrilhaNotFoundException(dto.getTrilhaId()));
            matricula.setTrilha(trilha);
        }

        if (dto.getDataInscricao() != null) {
            matricula.setDataInscricao(dto.getDataInscricao());
        }

        if (dto.getStatus() != null) {
            matricula.setStatus(dto.getStatus());
        }

        Matricula updated = matriculaRepository.save(matricula);
        return toDTO(updated);
    }

    public void delete(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new MatriculaNotFoundException(id);
        }
        matriculaRepository.deleteById(id);
    }

    private MatriculaDTO toDTO(Matricula m) {
        return MatriculaDTO.builder()
                .id(m.getId())
                .usuarioId(m.getUsuario().getId())
                .trilhaId(m.getTrilha().getId())
                .dataInscricao(m.getDataInscricao())
                .status(m.getStatus())
                .usuarioNome(m.getUsuario().getNome())
                .trilhaNome(m.getTrilha().getNome())
                .build();
    }
}