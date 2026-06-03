package pa.carreras.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * configura los beans de RestClient para comunicarse con el servicio de
 * atletas y el de categorias, cada bean tiene un nombre distinto
 */
@Configuration
public class RestClientConfig {

    /**
     * url base del servicio de atletas, se lee del application.properties
     */
    @Value("${triatlon.api.url}")
    private String triatlonUrl;

    /**
     * url base del servicio de categorias, se lee del application.properties
     */
    @Value("${categorias.api.url}")
    private String categoriasUrl;

    /**
     * crea el RestClient para el servicio de atletas
     * @return RestClient con la url base del servicio
     */
    @Bean
    public RestClient atletaRestClient() {
        return RestClient.builder()
                .baseUrl(triatlonUrl)
                .build();
    }

    /**
     * crea el RestClient para el servicio de categorias
     * @return RestClient con la url base del servicio
     */
    @Bean
    public RestClient categoriaRestClient() {
        return RestClient.builder()
                .baseUrl(categoriasUrl)
                .build();
    }
}