package globalsolution.upskillApi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "competencias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Competencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String categoria;

    @Column(columnDefinition = "TEXT")
    private String descricao;
}

