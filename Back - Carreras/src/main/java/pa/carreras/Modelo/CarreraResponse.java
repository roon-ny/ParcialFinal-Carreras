package pa.carreras.Modelo;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * dto que contiene los datos de una carrera para ser enviado al cliente,
 * no tiene anotaciones jpa ni logica de negocio
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarreraResponse {

    /**
     * id de la carrera generado por la base de datos
     */
    private Long id;

    /**
     * nombre de la carrera tal cual se registro en la base de datos
     */
    private String nombre;

    /**
     * ubicacion geografica de la carrera tal cual se registro
     */
    private String ubicacion;

    /**
     * fecha de ejecucion de la carrera como LocalDate solo fecha sin hora
     */
    private LocalDate fechaEjecucion;

    /**
     * nivel de dificultad de la carrera en escala del 1 al 5
     */
    private Integer nivelDificultad;

    /**
     * descripcion de para quien esta disenada la carrera
     */
    private String paraQuien;

    /**
     * identificador de la categoria asociada a la carrera
     */
    private String identificacionCategoria;

    /**
     * identificador de la carrera
     */
    private String identificacionCarrera;
}