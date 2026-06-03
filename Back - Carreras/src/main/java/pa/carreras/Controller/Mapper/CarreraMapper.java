package pa.carreras.Controller.Mapper;

import org.springframework.stereotype.Component;
import pa.carreras.Modelo.Carrera;
import pa.carreras.Modelo.CarreraResponse;

/**
 * mapper que convierte entidades Carrera en objetos CarreraResponse, concentra
 * la logica de conversion en un solo lugar para que ni el servicio ni el
 * controlador tengan que saber como estan armados los modelos por dentro,
 * siguiendo el mismo patron del AtletaMapper del primer proyecto
 */
@Component
public class CarreraMapper {

    /**
     * toma una entidad Carrera de la base de datos y la convierte en un
     * CarreraResponse listo para ser serializado a JSON, copia campo por campo
     * sin ningun procesamiento adicional porque no hay binarios como en el
     * atleta con la foto
     *
     * @param carrera entidad Carrera que viene del repositorio
     * @return CarreraResponse con los mismos datos listo para enviar al frontend
     */
    public CarreraResponse toResponse(Carrera carrera) {
        CarreraResponse cr = new CarreraResponse();
        cr.setId(carrera.getId());
        cr.setNombre(carrera.getNombre());
        cr.setUbicacion(carrera.getUbicacion());
        cr.setFechaEjecucion(carrera.getFechaEjecucion());
        cr.setNivelDificultad(carrera.getNivelDificultad());
        cr.setParaQuien(carrera.getParaQuien());
        cr.setIdentificacionCategoria(carrera.getIdentificacionCategoria());
        cr.setIdentificacionCarrera(carrera.getIdentificacionCarrera());
        return cr;
    }   
}
