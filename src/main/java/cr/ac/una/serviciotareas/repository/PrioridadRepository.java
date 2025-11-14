package cr.ac.una.serviciotareas.repository;

import cr.ac.una.serviciotareas.entity.Prioridad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PrioridadRepository extends JpaRepository<Prioridad, Long> {
    Optional<Prioridad> findByNivel(String nivel);
}