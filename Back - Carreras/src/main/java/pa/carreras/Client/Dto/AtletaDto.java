package pa.carreras.Client.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * dto para deserializar los datos de un atleta que vienen del servicio
 * de atletas, solo contiene los campos necesarios, ademas q vive en memoria
 */
@Data
@NoArgsConstructor
public class AtletaDto {

    /**
     * id interno del atleta en el servicio de atletas
     */
    private Long id;

    /**
     * numero de documento del atleta, se usa como identificador en este proyecto
     */
    private String identificacion;

    /**
     * nombre completo del atleta
     */
    private String nombre;

    /**
     * edad en anos del atleta
     */
    private int edad;

    /**
     * genero del atleta, como string por que no se comparte el enum
     */
    private String genero;

    /**
     * correo electronico del atleta
     */
    private String email;

    /**
     * categoria del atleta, como string porque el enum es del otro servicio
     */
    private String categoria;

    /**
     * especialidad del atleta, como string por la misma razon
     */
    private String especialidad;

    /**
     * true si compite en cross, false para carretera
     */
    private boolean modalidadCross;

    /**
     * foto en base64, lista para usar en img
     */
    private String fotoBase64;

    /**
     * identificacion del atleta
     */
    private String identificacionAtleta;
}