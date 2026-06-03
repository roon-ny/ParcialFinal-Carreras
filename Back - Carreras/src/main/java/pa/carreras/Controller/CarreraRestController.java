package pa.carreras.Controller;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import pa.carreras.Client.Dto.AtletaDto;
import pa.carreras.Client.Dto.CategoriaDto;
import pa.carreras.Modelo.Carrera;
import pa.carreras.Modelo.CarreraResponse;
import pa.carreras.Modelo.Inscripcion;
import pa.carreras.Service.ICarreraService;

/**
 * controlador REST del proyecto de carreras, expone endpoints para gestionar
 * carreras e inscripciones, no tiene logica de negocio, solo delega al servicio
 * y arma las respuestas http
 */
@RestController
@RequestMapping("/carreras")
public class CarreraRestController {

    /**
     * servicio de carreras inyectado como interfaz
     */
    @Autowired
    private ICarreraService servicio;

    /**
     * registra una nueva carrera, recibe el json en el cuerpo y lo valida
     *
     * @param carrera objeto carrera deserializado del json
     * @return response con los datos guardados y codigo 201
     */
    @RequestMapping(value = "/registrar", method = RequestMethod.POST)
    public ResponseEntity<CarreraResponse> registrar(@Valid @RequestBody Carrera carrera) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrar(carrera));
    }

    /**
     * consulta una carrera por su identificacion pasada en la url
     *
     * @param identificacionCarrera id de la carrera en la ruta
     * @return response de la carrera si existe, o 404 si no
     */
    @RequestMapping(value = "/consultar/{identificacionCarrera}", method = RequestMethod.GET)
    public ResponseEntity<CarreraResponse> consultarPorIdentificacion(@PathVariable String identificacionCarrera) {
        return ResponseEntity.ok(servicio.consultarPorIdentificacion(identificacionCarrera));
    }

    /**
     * devuelve todas las carreras registradas, si no hay devuelve lista vacia
     *
     * @return lista de responses de todas las carreras
     */
    @RequestMapping(value = "/consultar/todas", method = RequestMethod.GET)
    public ResponseEntity<List<CarreraResponse>> consultarTodas() {
        return ResponseEntity.ok(servicio.consultarTodas());
    }

    /**
     * consulta los atletas inscritos en una carrera, el servicio trae los datos
     * completos desde el servicio de atletas
     *
     * @param identificacionCarrera id de la carrera
     * @return lista de dto de atletas inscritos
     */
    @RequestMapping(value = "/consultar/atletas/{identificacionCarrera}", method = RequestMethod.GET)
    public ResponseEntity<List<AtletaDto>> consultarAtletasInscritos(@PathVariable String identificacionCarrera) {
        return ResponseEntity.ok(servicio.consultarAtletasInscritos(identificacionCarrera));
    }

    /**
     * consulta la categoria de una carrera, el servicio obtiene los datos desde
     * el servicio de categorias usando el id que tiene la carrera
     *
     * @param identificacionCarrera id de la carrera
     * @return dto de la categoria asociada
     */
    @RequestMapping(value = "/consultar/categoria/{identificacionCarrera}", method = RequestMethod.GET)
    public ResponseEntity<CategoriaDto> consultarCategoria(@PathVariable String identificacionCarrera) {
        return ResponseEntity.ok(servicio.consultarCategoria(identificacionCarrera));
    }

    /**
     * actualiza solo la ubicacion de una carrera
     *
     * @param identificacionCarrera id de la carrera a modificar
     * @param ubicacion nueva ubicacion
     * @return response con la ubicacion actualizada
     */
    @RequestMapping(value = "/actualizar/ubicacion/{identificacionCarrera}", method = RequestMethod.PATCH)
    public ResponseEntity<CarreraResponse> actualizarUbicacion(
            @PathVariable String identificacionCarrera,
            @RequestParam String ubicacion) {
        return ResponseEntity.ok(servicio.actualizarUbicacion(identificacionCarrera, ubicacion));
    }

    /**
     * actualiza solo la fecha de ejecucion de una carrera
     *
     * @param identificacionCarrera id de la carrera
     * @param fechaEjecucion nueva fecha en formato yyyy-mm-dd
     * @return response con la fecha actualizada
     */
    @RequestMapping(value = "/actualizar/fecha/{identificacionCarrera}", method = RequestMethod.PATCH)
    public ResponseEntity<CarreraResponse> actualizarFecha(
            @PathVariable String identificacionCarrera,
            @RequestParam LocalDate fechaEjecucion) {
        return ResponseEntity.ok(servicio.actualizarFecha(identificacionCarrera, fechaEjecucion));
    }

    /**
     * inscribe un atleta en una carrera, verifica que ambos existan
     *
     * @param identificacionCarrera id de la carrera
     * @param identificacionAtleta documento del atleta
     * @return inscripcion guardada con codigo 201
     */
    @RequestMapping(value = "/{identificacionCarrera}/inscribir/{identificacionAtleta}", method = RequestMethod.POST)
    public ResponseEntity<Inscripcion> inscribirAtleta(
            @PathVariable String identificacionCarrera,
            @PathVariable String identificacionAtleta) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(servicio.inscribirAtleta(identificacionCarrera, identificacionAtleta));
    }

    /**
     * elimina una carrera por su identificacion
     *
     * @param identificacionCarrera id de la carrera a borrar
     * @return mapa con mensaje de confirmacion
     */
    @RequestMapping(value = "/eliminar/{identificacionCarrera}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable String identificacionCarrera) {
        servicio.eliminar(identificacionCarrera);
        return ResponseEntity.ok(Map.of("mensaje", "Carrera con identificacionc " + identificacionCarrera + " eliminada correctamente"));
    }

    /**
     * elimina un atleta de la carrera en la que estaba inscrito
     *
     * @param identificacionAtleta documento del atleta
     * @return mapa con mensaje de confirmacion
     */
    @RequestMapping(value = "/eliminar/atleta/{identificacionAtleta}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, String>> eliminarAtletaDeCarrera(
            @PathVariable String identificacionAtleta) {
        servicio.eliminarAtletaDeCarrera(identificacionAtleta);
        return ResponseEntity.ok(Map.of(
                "mensaje", "Atleta con identificacion " + identificacionAtleta
                + " eliminado de la carrera correctamente"));
    }

    /**
     * elimina la referencia a la categoria de una carrera
     *
     * @param identificacionCarrera id de la carrera
     * @return mapa con mensaje de confirmacion
     */
    @RequestMapping(value = "/eliminar/categoria/{identificacionCarrera}", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, String>> eliminarCategoriaDeCarrera(
            @PathVariable String identificacionCarrera) {
        servicio.eliminarCategoriaDeCarrera(identificacionCarrera);
        return ResponseEntity.ok(Map.of(
                "mensaje", "Categoria eliminada de la carrera " + identificacionCarrera + " correctamente"
        ));
    }

    /**
     * consulta todas las carreras que pertenecen a una categoria
     *
     * @param identificacionCategoria id de la categoria
     * @return lista de responses de carreras de esa categoria
     */
    @RequestMapping(value = "/consultar/carreras/categoria/{identificacionCategoria}", method = RequestMethod.GET)
    public ResponseEntity<List<CarreraResponse>> consultarPorCategoria(
            @PathVariable String identificacionCategoria) {
        return ResponseEntity.ok(servicio.consultarPorCategoria(identificacionCategoria));
    }
}