package cr.ac.una.serviciotareas.repository;

import cr.ac.una.serviciotareas.entity.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByFecha(LocalDate fecha);
    List<Tarea> findByFechaAndCompletada(LocalDate fecha, Boolean completada);
}