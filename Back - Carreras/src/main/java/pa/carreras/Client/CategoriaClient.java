package pa.carreras.Client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import pa.carreras.Client.Dto.CategoriaDto;

/**
 * componente que hace llamadas REST al servicio de categorias, se usa cuando
 * se necesitan los datos completos de una categoria a partir de su id
 */
@Component
public class CategoriaClient {

    /**
     * RestClient inyectado para comunicarse con el servicio de categorias
     */
    @Autowired
    @Qualifier("categoriaRestClient")
    private RestClient categoriaRestClient;

    /**
     * consulta una categoria por su identificador, llama y devuelve los datos de la categoria
     *
     * @param identificacionCategoria id de la categoria a buscar
     * @return CategoriaDto con los datos de la categoria encontrada
     */
    public CategoriaDto consultarCategoria(String identificacionCategoria) {
        return categoriaRestClient.get()
                .uri("/categorias/consultar/{id}", identificacionCategoria)
                .retrieve()
                .body(CategoriaDto.class);
    }
}