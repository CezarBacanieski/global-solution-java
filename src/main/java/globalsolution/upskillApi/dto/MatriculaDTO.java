package globalsolution.upskillApi.dto;

import globalsolution.upskillApi.model.StatusMatricula;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatriculaDTO {

    private Long id;

    @NotNull(message = "ID do usuário é obrigatório")
    private Long usuarioId;

    @NotNull(message = "ID da trilha é obrigatório")
    private Long trilhaId;

    private LocalDate dataInscricao;

    @NotNull(message = "Status é obrigatório")
    private StatusMatricula status;

    private String usuarioNome;
    private String trilhaNome;
}