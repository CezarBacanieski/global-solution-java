package globalsolution.upskillApi.repository;

import globalsolution.upskillApi.model.Matricula;
import globalsolution.upskillApi.model.StatusMatricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    List<Matricula> findByUsuarioId(Long usuarioId);

    List<Matricula> findByTrilhaId(Long trilhaId);

    List<Matricula> findByStatus(StatusMatricula status);

    @Query("SELECT m FROM Matricula m WHERE m.usuario.id = :usuarioId AND m.trilha.id = :trilhaId")
    List<Matricula> findByUsuarioAndTrilha(@Param("usuarioId") Long usuarioId, @Param("trilhaId") Long trilhaId);
}