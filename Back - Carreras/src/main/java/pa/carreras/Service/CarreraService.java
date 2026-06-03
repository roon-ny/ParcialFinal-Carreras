package pa.carreras.Service;

import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pa.carreras.Client.AtletaClient;
import pa.carreras.Client.CategoriaClient;
import pa.carreras.Client.Dto.AtletaDto;
import pa.carreras.Client.Dto.CategoriaDto;
import pa.carreras.Controller.Errores.CarreraNoEncontrada;
import pa.carreras.Controller.Errores.CamposFaltantes;
import pa.carreras.Controller.Mapper.CarreraMapper;
import pa.carreras.Modelo.Carrera;
import pa.carreras.Modelo.CarreraResponse;
import pa.carreras.Modelo.Inscripcion;
import pa.carreras.Repository.CarreraRepository;
import pa.carreras.Repository.InscripcionRepository;

/**
 * implementa la logica de negocio del sistema de carreras, valida campos, busca
 * y guarda carreras, y coordina llamadas a los clientes de atletas y
 * categorias, no maneja conversion de datos ni excepciones
 */
@Service
public class CarreraService implements ICarreraService {

    /**
     * repositorio de carreras para acceder a la base de datos
     */
    @Autowired
    private CarreraRepository repositorio;

    /**
     * repositorio de inscripciones
     */
    @Autowired
    private InscripcionRepository inscripcionRepositorio;

    /**
     * convierte entidades Carrera en CarreraResponse
     */
    @Autowired
    private CarreraMapper mapper;

    /**
     * cliente para consultar atletas al servicio de atletas
     */
    @Autowired
    private AtletaClient atletaClient;

    /**
     * cliente para consultar categorias al servicio de categorias
     */
    @Autowired
    private CategoriaClient categoriaClient;

    /**
     * valida que los campos obligatorios de la carrera no esten vacios o nulos,
     * si alguno falta lanza CamposFaltantes con el mensaje del campo
     *
     * @param carrera objeto a validar
     */
    private void validarCampos(Carrera carrera) {
        if (carrera.getNombre() == null || carrera.getNombre().isBlank()) {
            throw new CamposFaltantes("Falta rellenar el campo: Nombre");
        }
        if (carrera.getUbicacion() == null || carrera.getUbicacion().isBlank()) {
            throw new CamposFaltantes("Falta rellenar el campo: Ubicacion");
        }
        if (carrera.getFechaEjecucion() == null) {
            throw new CamposFaltantes("Falta rellenar el campo: Fecha de ejecucion");
        }
        if (carrera.getNivelDificultad() == null) {
            throw new CamposFaltantes("Falta rellenar el campo: Nivel de dificultad");
        }
        if (carrera.getNivelDificultad() < 1 || carrera.getNivelDificultad() > 5) {
            throw new CamposFaltantes("El nivel de dificultad debe estar entre 1 y 5");
        }
        if (carrera.getParaQuien() == null || carrera.getParaQuien().isBlank()) {
            throw new CamposFaltantes("Falta rellenar el campo: Para quien");
        }
        if (carrera.getIdentificacionCategoria() == null) {
            throw new CamposFaltantes("Falta el identificacion de la categoria");
        }
    }

    /**
     * busca una carrera por su identificacion publica, si no existe lanza
     * CarreraNoEncontrada
     *
     * @param identificacionCarrera id de la carrera
     * @return la carrera encontrada
     */
    private Carrera buscarPorIdentificacion(String identificacionCarrera) {
        Optional<Carrera> optional = repositorio.findByIdentificacionCarrera(identificacionCarrera);
        if (optional.isEmpty()) {
            throw new CarreraNoEncontrada(identificacionCarrera);
        }
        return optional.get();
    }

    /**
     * registra una nueva carrera, valida campos y la guarda en la base de datos
     *
     * @param carrera objeto con los datos de la carrera
     * @return response con los datos guardados
     */
    @Override
    public CarreraResponse registrar(Carrera carrera) {
        validarCampos(carrera);
        Carrera guardada = repositorio.save(carrera);
        return mapper.toResponse(guardada);
    }

    /**
     * consulta una carrera por su identificacion publica
     *
     * @param identificacionCarrera id de la carrera
     * @return response de la carrera encontrada
     */
    @Override
    public CarreraResponse consultarPorIdentificacion(String identificacionCarrera) {
        return mapper.toResponse(buscarPorIdentificacion(identificacionCarrera));
    }

    /**
     * devuelve todas las carreras registradas, si no hay devuelve lista vacia
     *
     * @return lista de responses de todas las carreras
     */
    @Override
    public List<CarreraResponse> consultarTodas() {
        return repositorio.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    /**
     * consulta los atletas inscritos en una carrera, verifica que la carrera
     * exista y trae los datos de cada atleta desde el servicio de atletas
     *
     * @param identificacionCarrera id de la carrera
     * @return lista de dto de atletas inscritos
     */
    @Override
    public List<AtletaDto> consultarAtletasInscritos(String identificacionCarrera) {
        buscarPorIdentificacion(identificacionCarrera);
        return inscripcionRepositorio.findByIdentificacionCarrera(identificacionCarrera).stream()
                .map(inscripcion -> atletaClient.obtenerPorIdentificacion(inscripcion.getIdentificacionAtleta()))
                .toList();
    }

    /**
     * consulta la categoria de una carrera, obtiene el id de categoria de la
     * carrera y lo usa para traer los datos completos desde el servicio de
     * categorias
     *
     * @param identificacionCarrera id de la carrera
     * @return dto de la categoria
     */
    @Override
    public CategoriaDto consultarCategoria(String identificacionCarrera) {
        Carrera carrera = buscarPorIdentificacion(identificacionCarrera);

        if (carrera.getIdentificacionCategoria() == null || carrera.getIdentificacionCategoria().isBlank()) {
            throw new CamposFaltantes("La carrera con identificacion " + identificacionCarrera + " no tiene una categoria asignada");
        }
        return categoriaClient.consultarCategoria(carrera.getIdentificacionCategoria());
    }

    /**
     * actualiza solo la ubicacion de una carrera, valida que no este vacia
     *
     * @param identificacionCarrera id de la carrera
     * @param ubicacion nueva ubicacion
     * @return response con la ubicacion actualizada
     */
    @Override
    public CarreraResponse actualizarUbicacion(String identificacionCarrera, String ubicacion) {
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new CamposFaltantes("La ubicacion no puede estar vacia");
        }
        Carrera carrera = buscarPorIdentificacion(identificacionCarrera);
        carrera.setUbicacion(ubicacion);
        return mapper.toResponse(repositorio.save(carrera));
    }

    /**
     * actualiza solo la fecha de ejecucion de una carrera
     *
     * @param identificacionCarrera id de la carrera
     * @param fechaEjecucion nueva fecha
     * @return response con la fecha actualizada
     */
    @Override
    public CarreraResponse actualizarFecha(String identificacionCarrera, LocalDate fechaEjecucion) {
        if (fechaEjecucion == null) {
            throw new CamposFaltantes("La fecha de ejecucion no puede estar vacia");
        }
        Carrera carrera = buscarPorIdentificacion(identificacionCarrera);
        carrera.setFechaEjecucion(fechaEjecucion);
        return mapper.toResponse(repositorio.save(carrera));
    }

    /**
     * inscribe un atleta en una carrera, verifica que la carrera y el atleta
     * existan, luego crea la inscripcion y la guarda
     *
     * @param identificacionCarrera id de la carrera
     * @param identificacionAtleta documento del atleta
     * @return inscripcion guardada
     */
    @Override
    public Inscripcion inscribirAtleta(String identificacionCarrera, String identificacionAtleta) {
        buscarPorIdentificacion(identificacionCarrera);
        atletaClient.obtenerPorIdentificacion(identificacionAtleta);

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setIdentificacionCarrera(identificacionCarrera);
        inscripcion.setIdentificacionAtleta(identificacionAtleta);
        return inscripcionRepositorio.save(inscripcion);
    }

    /**
     * elimina una carrera por su identificacion (que no es la llave primaria),
     * por eso usamos @Transactional ya que spring necesita una transaccion activa
     * para ejecutar metodos delete personalizados que no sean por el id
     *
     * @param identificacionCarrera id publico de la carrera a eliminar
     */
    @Override
    @Transactional
    public void eliminar(String identificacionCarrera) {
        buscarPorIdentificacion(identificacionCarrera);
        repositorio.deleteByIdentificacionCarrera(identificacionCarrera);
    }

    /**
     * elimina la inscripcion de un atleta, si no existe lanza excepcion
     *
     * @param identificacionAtleta documento del atleta
     */
    @Override
    public void eliminarAtletaDeCarrera(String identificacionAtleta) {
        Inscripcion inscripcion = inscripcionRepositorio
                .findByIdentificacionAtleta(identificacionAtleta)
                .orElseThrow(() -> new CamposFaltantes(
                "El atleta con identificacion " + identificacionAtleta
                + " no esta inscrito en ninguna carrera"));
        inscripcionRepositorio.deleteById(inscripcion.getId());
    }

    /**
     * elimina la referencia a la categoria de una carrera, dejando el campo
     * vacio
     *
     * @param identificacionCarrera id de la carrera
     */
    @Override
    public void eliminarCategoriaDeCarrera(String identificacionCarrera) {
        Carrera carrera = buscarPorIdentificacion(identificacionCarrera);
        carrera.setIdentificacionCategoria("");
        repositorio.save(carrera);
    }

    /**
     * consulta todas las carreras que pertenecen a una categoria
     *
     * @param identificacionCategoria id de la categoria
     * @return lista de responses de carreras de esa categoria
     */
    @Override
    public List<CarreraResponse> consultarPorCategoria(String identificacionCategoria) {
        return repositorio.findByIdentificacionCategoria(identificacionCategoria).stream()
                .map(mapper::toResponse)
                .toList();
    }
}
