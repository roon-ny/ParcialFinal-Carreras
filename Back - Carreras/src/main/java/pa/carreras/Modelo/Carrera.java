package pa.carreras.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * entidad que representa una carrera de triatlon, se persiste en la tabla
 * Carreras de mysql, contiene los datos basicos de la carrera y la referencia
 * a la categoria por su identificador
 */
@Entity
@Data
@Table(name = "Carreras")
@NoArgsConstructor
@AllArgsConstructor
public class Carrera {

    /**
     * identificador unico generado por la base de datos con auto_increment
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * nombre de la carrera, no puede estar vacio
     */
    @NotBlank(message = "El nombre de la carrera es obligatorio")
    @Column(name = "nombre", nullable = false)
    private String nombre;

    /**
     * ubicacion geografica de la carrera, no puede estar vacia
     */
    @NotBlank(message = "La ubicacion es obligatoria")
    @Column(name = "ubicacion", nullable = false)
    private String ubicacion;

    /**
     * fecha de la carrera, solo fecha sin hora, no puede ser nula
     */
    @NotNull(message = "La fecha de ejecucion es obligatoria")
    @Column(name = "fecha_ejecucion", nullable = false)
    private LocalDate fechaEjecucion;

    /**
     * nivel de dificultad del 1 al 5, 1 es facil, 5 es dificil
     */
    @NotNull(message = "El nivel de dificultad es obligatorio")
    @Min(value = 1, message = "El nivel minimo de dificultad es 1")
    @Max(value = 5, message = "El nivel maximo de dificultad es 5")
    @Column(name = "nivel_dificultad", nullable = false)
    private Integer nivelDificultad;

    /**
     * descripcion de para quien esta disenada la carrera, no puede estar vacia
     */
    @NotBlank(message = "La descripcion de para quien es la carrera es obligatoria")
    @Column(name = "para_quien", nullable = false, columnDefinition = "TEXT")
    private String paraQuien;

    /**
     * identificador de la categoria a la que pertenece la carrera, apunta a un
     * registro en el servicio de categorias
     */
    @NotNull(message = "El identificacion de la categoria es obligatorio")
    @Column(name = "identificacion_categoria", nullable = false)
    private String identificacionCategoria;

    /**
     * identificador unico y publico de la carrera, se usa como llave foranea
     * en otros servicios, no puede repetirse en la base de datos
     */
    @NotNull(message = "El identificacion de la carrera es obligatorio")
    @Column(name = "identificacion_carrera", nullable = false, unique = true)
    private String identificacionCarrera;
}