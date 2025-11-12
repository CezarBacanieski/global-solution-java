package globalsolution.upskillApi.controller;

import globalsolution.upskillApi.dto.TrilhaDTO;
import globalsolution.upskillApi.service.TrilhaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/trilhas")
@Tag(name = "Trilhas de Aprendizagem", description = "Endpoints para gerenciar trilhas de upskilling/reskilling")
public class TrilhaController {

    private final TrilhaService trilhaService;

    public TrilhaController(TrilhaService trilhaService) {
        this.trilhaService = trilhaService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as trilhas", description = "Retorna a lista completa de trilhas disponíveis")
    public ResponseEntity<List<TrilhaDTO>> listAll() {
        return ResponseEntity.ok(trilhaService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca trilha por ID", description = "Retorna os dados de uma trilha específica pelo ID")
    public ResponseEntity<TrilhaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(trilhaService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Cria nova trilha", description = "Registra uma nova trilha de aprendizagem na plataforma")
    public ResponseEntity<TrilhaDTO> create(@RequestBody @Valid TrilhaDTO dto) {
        TrilhaDTO created = trilhaService.create(dto);
        return ResponseEntity.created(URI.create("/trilhas/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza trilha", description = "Atualiza os dados de uma trilha existente")
    public ResponseEntity<TrilhaDTO> update(@PathVariable Long id, @RequestBody @Valid TrilhaDTO dto) {
        return ResponseEntity.ok(trilhaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove trilha", description = "Exclui uma trilha do sistema")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trilhaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}