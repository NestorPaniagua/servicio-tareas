package cr.ac.una.serviciotareas.repository;

import cr.ac.una.serviciotareas.entity.Clima;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClimaRepository extends JpaRepository<Clima, Long> {
    Optional<Clima> findByTipo(String tipo);
}