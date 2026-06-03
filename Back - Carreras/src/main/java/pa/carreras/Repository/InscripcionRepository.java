    package pa.carreras.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pa.carreras.Modelo.Inscripcion;

/**
 * repositorio para acceder a los datos de la entidad Inscripcion,
 * extiende JpaRepository con la entidad y el tipo de id Long,
 * incluye metodos para buscar por carrera, por atleta y eliminar
 */
@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    /**
     * busca todas las inscripciones de una carrera por su identificacion
     * @param identificacionCarrera id publico de la carrera
     * @return lista de inscripciones de esa carrera, o vacia si no hay
     */
    List<Inscripcion> findByIdentificacionCarrera(String identificacionCarrera);

    /**
     * busca una inscripcion por la identificacion del atleta,
     * asume que un atleta solo puede estar inscrito en una carrera a la vez
     * @param identificacionAtleta documento del atleta
     * @return optional con la inscripcion si existe, vacio si no
     */
    Optional<Inscripcion> findByIdentificacionAtleta(String identificacionAtleta);

    /**
     * elimina una inscripcion por la identificacion del atleta
     * @param identificacionAtleta documento del atleta a desinscribir
     */
    void deleteByIdentificacionAtleta(String identificacionAtleta);
}