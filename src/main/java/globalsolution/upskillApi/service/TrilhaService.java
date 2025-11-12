package globalsolution.upskillApi.service;

import globalsolution.upskillApi.dto.TrilhaDTO;
import globalsolution.upskillApi.exception.TrilhaNotFoundException;
import globalsolution.upskillApi.model.Competencia;
import globalsolution.upskillApi.model.Trilha;
import globalsolution.upskillApi.repository.CompetenciaRepository;
import globalsolution.upskillApi.repository.TrilhaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TrilhaService {

    private final TrilhaRepository trilhaRepository;
    private final CompetenciaRepository competenciaRepository;

    public TrilhaService(TrilhaRepository trilhaRepository, CompetenciaRepository competenciaRepository) {
        this.trilhaRepository = trilhaRepository;
        this.competenciaRepository = competenciaRepository;
    }

    public List<TrilhaDTO> findAll() {
        return trilhaRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public TrilhaDTO findById(Long id) {
        return trilhaRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new TrilhaNotFoundException(id));
    }

    @Transactional
    public TrilhaDTO create(TrilhaDTO dto) {
        Trilha trilha = Trilha.builder()
                .nome(dto.getNome())
                .descricao(dto.getDescricao())
                .nivel(dto.getNivel())
                .cargaHoraria(dto.getCargaHoraria())
                .focoPrincipal(dto.getFocoPrincipal())
                .competencias(resolveCompetencias(dto.getCompetenciasIds()))
                .build();
        Trilha saved = trilhaRepository.save(trilha);
        return toDTO(saved);
    }

    @Transactional
    public TrilhaDTO update(Long id, TrilhaDTO dto) {
        Trilha trilha = trilhaRepository.findById(id).orElseThrow(() -> new TrilhaNotFoundException(id));
        trilha.setNome(dto.getNome());
        trilha.setDescricao(dto.getDescricao());
        trilha.setNivel(dto.getNivel());
        trilha.setCargaHoraria(dto.getCargaHoraria());
        trilha.setFocoPrincipal(dto.getFocoPrincipal());
        trilha.setCompetencias(resolveCompetencias(dto.getCompetenciasIds()));
        Trilha updated = trilhaRepository.save(trilha);
        return toDTO(updated);
    }

    public void delete(Long id) {
        if (!trilhaRepository.existsById(id)) throw new TrilhaNotFoundException(id);
        trilhaRepository.deleteById(id);
    }

    private Set<Competencia> resolveCompetencias(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) return new HashSet<>();
        return ids.stream().map(i -> competenciaRepository.findById(i).orElse(null))
                .filter(c -> c != null).collect(Collectors.toSet());
    }

    private TrilhaDTO toDTO(Trilha t) {
        Set<Long> compIds = t.getCompetencias() == null ? Set.of() : t.getCompetencias().stream().map(Competencia::getId).collect(Collectors.toSet());
        return TrilhaDTO.builder()
                .id(t.getId())
                .nome(t.getNome())
                .descricao(t.getDescricao())
                .nivel(t.getNivel())
                .cargaHoraria(t.getCargaHoraria())
                .focoPrincipal(t.getFocoPrincipal())
                .competenciasIds(compIds)
                .build();
    }
}

