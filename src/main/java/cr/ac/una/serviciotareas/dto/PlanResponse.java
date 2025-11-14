package cr.ac.una.serviciotareas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanResponse {
    private List<TareaContenido> plan;
    private String mensaje;
    private Boolean viable;
}
