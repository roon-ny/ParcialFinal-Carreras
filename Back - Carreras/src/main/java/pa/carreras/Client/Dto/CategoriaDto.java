package pa.carreras.Client.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * dto para deserializar los datos de una categoria que vienen del servicio
 * de categorias, solo contiene los campos relevantes y vive en memoria
 */
@Data
@NoArgsConstructor
public class CategoriaDto {

    /**
     * id de la categoria en el servicio de categorias
     */
    private Long id;

    /**
     * nombre de la categoria, como Super Sprint o Ironman
     */
    private String nombre;

    /**
     * tipo de categoria, por ejemplo Por Distancia, Por Edad o Por Terreno
     */
    private String tipo;

    /**
     * descripcion de las distancias o caracteristicas de la categoria
     */
    private String descripcion;

    /**
     * recomendacion de para quien es esta categoria
     */
    private String recomendacion;

    /**
     * identificacion de la categoria, campo auxiliar para compatibilidad
     */
    private String identificacionCategoria;
}