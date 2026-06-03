package pa.carreras.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * entidad que representa la inscripcion de un atleta en una carrera, es la
 * tabla intermedia que relaciona las carreras con los atletas, guarda solo los
 * identificadores de cada uno
 */
/**
 * la restriccion uniqueConstraints sobre las columnas identificacion_carrera y
 * identificacion_atleta evita que un mismo atleta se inscriba dos veces en la
 * misma carrera, porque la combinacion de los dos campos no se puede repetir en
 * la base de datos
 */
@Entity
@Data
@Table(name = "Inscripciones", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"identificacion_carrera", "identificacion_atleta"})
})
@NoArgsConstructor
@AllArgsConstructor
public class Inscripcion {

    /**
     * identificador unico de la inscripcion generado por la base de datos, no
     * tiene significado de negocio
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * identificacion de la carrera en la que esta inscrito el atleta, no puede
     * ser nula
     */
    @NotNull(message = "El identificacion de la carrera es obligatorio")
    @Column(name = "identificacion_carrera", nullable = false)
    private String identificacionCarrera;

    /**
     * identificacion del atleta inscritono puede estar
     * vacia
     */
    @NotBlank(message = "La identificacion del atleta es obligatoria")
    @Column(name = "identificacion_atleta", nullable = false)
    private String identificacionAtleta;
}
