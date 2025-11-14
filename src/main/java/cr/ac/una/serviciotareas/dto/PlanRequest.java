package cr.ac.una.serviciotareas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanRequest {
    private Integer tiempoDisponible;
    private String climaActual;
    private String fecha;
}
