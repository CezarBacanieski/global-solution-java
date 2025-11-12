package globalsolution.upskillApi.controller;

import globalsolution.upskillApi.dto.MatriculaDTO;
import globalsolution.upskillApi.model.StatusMatricula;
import globalsolution.upskillApi.service.MatriculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/matriculas")
@Tag(name = "Matrículas", description = "Endpoints para gerenciar matrículas de usuários em trilhas de aprendizagem")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as matrículas", description = "Retorna todas as matrículas cadastradas no sistema")
    public ResponseEntity<List<MatriculaDTO>> listAll() {
        return ResponseEntity.ok(matriculaService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca matrícula por ID", description = "Retorna uma matrícula específica pelo ID")
    public ResponseEntity<MatriculaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(matriculaService.findById(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Lista matrículas por usuário", description = "Retorna todas as matrículas de um usuário específico")
    public ResponseEntity<List<MatriculaDTO>> getByUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(matriculaService.findByUsuarioId(usuarioId));
    }

    @GetMapping("/trilha/{trilhaId}")
    @Operation(summary = "Lista matrículas por trilha", description = "Retorna todas as matrículas de uma trilha específica")
    public ResponseEntity<List<MatriculaDTO>> getByTrilha(@PathVariable Long trilhaId) {
        return ResponseEntity.ok(matriculaService.findByTrilhaId(trilhaId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Lista matrículas por status", description = "Filtra matrículas por status (EM_ANDAMENTO, CONCLUIDA, etc.)")
    public ResponseEntity<List<MatriculaDTO>> getByStatus(@PathVariable StatusMatricula status) {
        return ResponseEntity.ok(matriculaService.findByStatus(status));
    }

    @PostMapping
    @Operation(summary = "Cria nova matrícula", description = "Matricula um usuário em uma trilha de aprendizagem")
    public ResponseEntity<MatriculaDTO> create(@RequestBody @Valid MatriculaDTO dto) {
        MatriculaDTO created = matriculaService.create(dto);
        return ResponseEntity.created(URI.create("/matriculas/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza matrícula", description = "Atualiza dados de uma matrícula existente (ex: status)")
    public ResponseEntity<MatriculaDTO> update(@PathVariable Long id, @RequestBody @Valid MatriculaDTO dto) {
        return ResponseEntity.ok(matriculaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove matrícula", description = "Cancela ou exclui uma matrícula do sistema")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        matriculaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}