package pa.carreras.Controller.Errores;

/**
 * excepcion que se lanza cuando se consulta una carrera y no aparece en la
 * base de datos, extiende RuntimeException
 */
public class CarreraNoEncontrada extends RuntimeException {

    /**
     * crea la excepcion con la identificacion de la carrera que se busco
     * y no se encontro, asi queda claro cual fue la que no existe
     *
     * @param identificacionCarrera identificador de la carrera no encontrada
     */
    public CarreraNoEncontrada(String identificacionCarrera) {
        super("La carrera con el id: " + identificacionCarrera + " no fue encontrada");
    }
}