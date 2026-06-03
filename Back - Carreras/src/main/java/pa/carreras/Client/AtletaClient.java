package pa.carreras.Client;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import pa.carreras.Client.Dto.AtletaDto;

/**
 * componente que hace las llamadas REST al Back Triatlon del puerto 9000,
 * usando un RestClient, se usa para obtener datos de los atletas inscritos
 * en una carrera o cuando se elimina la inscripcion de un atleta
 */
@Component
public class AtletaClient {

    /**
     * RestClient del Back Triatlon inyectado por spring usando el nombre
     * atletaRestClient definido en la configuracion
     */
    @Autowired
    @Qualifier("atletaRestClient")
    private RestClient atletaRestClient;

    /**
     * trae todos los atletas del Back Triatlon, llama
     * y devuelve la listadee respuesta
     *
     * @return lista de AtletaDto con todos los atletas, o lista vacia si no hay
     */
    public List<AtletaDto> obtenerTodos() {
        return atletaRestClient.get()
                .uri("/atletas/consultar/todos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<AtletaDto>>() {});
    }

    /**
     * busca un atleta por su identificacion en el Back Triatlon, llamacon el query param identificacion,
     * se usa para traer los datos de los inscritos en una carrera
     *
     * @param identificacion numero de documento del atleta a buscar
     * @return AtletaDto con todos los datos del atleta encontrado
     */
    public AtletaDto obtenerPorIdentificacion(String identificacion) {
        return atletaRestClient.get()
                .uri("/atletas/consultar/identificacion?identificacion={id}", identificacion)
                .retrieve()
                .body(AtletaDto.class);
    }
}