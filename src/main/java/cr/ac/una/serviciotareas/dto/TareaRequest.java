package cr.ac.una.serviciotareas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TareaRequest {
    private String nombre;
    private String prioridad;
    private Integer tiempoEstimado;
    private String clima;
    private Long tareaDependenciaId;
    private LocalDate fecha;
}