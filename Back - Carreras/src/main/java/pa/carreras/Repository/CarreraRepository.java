package pa.carreras.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pa.carreras.Modelo.Carrera;

/**
 * repositorio para acceder a los datos de la entidad Carrera,
 * extiende JpaRepository con la entidad y el tipo de id Long,
 * incluye metodos adicionales para buscar y eliminar por identificacion
 */
@Repository
public interface CarreraRepository extends JpaRepository<Carrera, Long> {

    /**
     * busca una carrera por su identificacion 
     * @param identificacionCarrera id publico de la carrera
     * @return optional con la carrera si existe, vacio si no
     */
    Optional<Carrera> findByIdentificacionCarrera(String identificacionCarrera);

    /**
     * elimina una carrera por su identificacion 
     * @param identificacionCarrera id publico de la carrera a borrar
     */
    void deleteByIdentificacionCarrera(String identificacionCarrera);
    
    /**
     * busca todas las carreras que pertenecen a una categoria
     * @param identificacionCategoria id de la categoria
     * @return lista de carreras de esa categoria, o lista vacia si no hay
     */
    List<Carrera> findByIdentificacionCategoria(String identificacionCategoria);
}