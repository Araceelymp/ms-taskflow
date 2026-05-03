package cl.app.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Tarea {

    private Long id;
    @NotBlank(message = "Descripción es obligatorio")
    private String descripcion;
    @NotBlank(message = "Estado es obligatorio")
    private String estado;
    @NotBlank(message = "Prioridad es obligatorio")
    private String prioridad;
    @NotBlank(message = "El responsable es obligatorio")
    private String responsable;
}
