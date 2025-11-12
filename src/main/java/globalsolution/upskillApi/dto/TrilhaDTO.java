package globalsolution.upskillApi.dto;

import globalsolution.upskillApi.model.Nivel;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrilhaDTO {
    private Long id;

    @NotBlank(message = "Nome da trilha é obrigatório")
    @Size(max = 150)
    private String nome;

    private String descricao;

    @NotNull(message = "Nível é obrigatório")
    private Nivel nivel;

    @NotNull(message = "Carga horária é obrigatória")
    @Min(value = 1, message = "Carga horária deve ser positiva")
    private Integer cargaHoraria;

    @Size(max = 100)
    private String focoPrincipal;

    private Set<Long> competenciasIds;
}

