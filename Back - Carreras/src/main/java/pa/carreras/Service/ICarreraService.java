package pa.carreras.Service;

import java.time.LocalDate;
import java.util.List;
import pa.carreras.Client.Dto.AtletaDto;
import pa.carreras.Client.Dto.CategoriaDto;
import pa.carreras.Modelo.Carrera;
import pa.carreras.Modelo.CarreraResponse;
import pa.carreras.Modelo.Inscripcion;

/**
 * define los metodos del servicio de carreras: registrar, consultar,
 * actualizar, eliminar, inscribir atletas y consultar categoria
 */
public interface ICarreraService {

    /**
     * registra una nueva carrera validando campos obligatorios
     *
     * @param carrera objeto con los datos de la carrera
     * @return response con los datos guardados
     */
    CarreraResponse registrar(Carrera carrera);

    /**
     * busca una carrera por su identificacion publica
     *
     * @param identificacionCarrera id de la carrera
     * @return response de la carrera encontrada
     */
    CarreraResponse consultarPorIdentificacion(String identificacionCarrera);
            
    /**
     * devuelve todas las carreras registradas, si no hay devuelve lista vacia
     *
     * @return lista de responses de todas las carreras
     */
    List<CarreraResponse> consultarTodas();

    /**
     * consulta los atletas inscritos en una carrera, trae sus datos completos
     * desde el servicio de atletas usando el cliente correspondiente
     *
     * @param identificacionCarrera id de la carrera
     * @return lista de dto de atletas inscritos
     */
    List<AtletaDto> consultarAtletasInscritos(String identificacionCarrera);

    /**
     * consulta la categoria de una carrera, obtiene los datos desde el servicio
     * de categorias usando el id que tiene la carrera
     *
     * @param identificacionCarrera id de la carrera
     * @return dto de la categoria
     */
    CategoriaDto consultarCategoria(String identificacionCarrera);

    /**
     * actualiza solo la ubicacion de una carrera, valida que no este vacia
     *
     * @param identificacionCarrera id de la carrera
     * @param ubicacion nueva ubicacion
     * @return response con la ubicacion actualizada
     */
    CarreraResponse actualizarUbicacion(String identificacionCarrera, String ubicacion);

    /**
     * actualiza solo la fecha de ejecucion de una carrera
     *
     * @param identificacionCarrera id de la carrera
     * @param fechaEjecucion nueva fecha
     * @return response con la fecha actualizada
     */
    CarreraResponse actualizarFecha(String identificacionCarrera, LocalDate fechaEjecucion);

    /**
     * inscribe un atleta en una carrera, verifica que ambos existan
     *
     * @param identificacionCarrera id de la carrera
     * @param identificacionAtleta documento del atleta
     * @return inscripcion guardada
     */
    Inscripcion inscribirAtleta(String identificacionCarrera, String identificacionAtleta);

    /**
     * elimina una carrera por su identificacion, verifica que exista
     *
     * @param identificacionCarrera id de la carrera a eliminar
     */
    void eliminar(String identificacionCarrera);

    /**
     * elimina la inscripcion de un atleta de la carrera donde esta
     *
     * @param identificacionAtleta documento del atleta
     */
    void eliminarAtletaDeCarrera(String identificacionAtleta);
    
    /**
     * elimina la referencia a la categoria de una carrera
     *
     * @param identificacionCarrera id de la carrera
     */
    void eliminarCategoriaDeCarrera(String identificacionCarrera);
    
    /**
     * consulta todas las carreras que pertenecen a una categoria
     *
     * @param identificacionCategoria id de la categoria
     * @return lista de responses de carreras de esa categoria
     */
    List<CarreraResponse> consultarPorCategoria(String identificacionCategoria);
}