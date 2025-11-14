package cr.ac.una.serviciotareas.service;

import cr.ac.una.serviciotareas.dto.PlanResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Service
@Slf4j
public class AgendaService {
    private final WebClient client;

    public AgendaService(WebClient.Builder builder) {

        this.client = builder.baseUrl("http://SERVICI-OPROLOG").build();
    }


    public PlanResponse planificarTareas(Map<String, Object> request) {
        try {
            log.info("Enviando request a Prolog API para planificar tareas");
            log.info("Request body: {}", request);

            PlanResponse response = client.post()
                    .uri("/api/prolog/planificar")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(PlanResponse.class)
                    .block();

            log.info("Respuesta recibida de Prolog API: {}", response);

            return response;

        } catch (Exception e) {
            log.error("Error al comunicarse con Prolog API: {}", e.getMessage(), e);

            PlanResponse errorResponse = new PlanResponse();
            errorResponse.setViable(false);
            errorResponse.setMensaje("Error al comunicarse con el servicio de planificación: " + e.getMessage());

            return errorResponse;
        }
    }
}