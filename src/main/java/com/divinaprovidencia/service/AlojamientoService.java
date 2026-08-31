package com.divinaprovidencia.service;

import com.divinaprovidencia.model.Alojamiento;
import com.divinaprovidencia.repository.AlojamientoRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio encargado de manejar la lógica relacionada
 * con los alojamientos del sistema Divina Providencia.
 */
@Service
public class AlojamientoService {

    private final AlojamientoRepository alojamientoRepository;

    /**
     * Spring inyecta automáticamente el repositorio
     * mediante este constructor.
     *
     * @param alojamientoRepository repositorio de alojamientos
     */
    public AlojamientoService(
            AlojamientoRepository alojamientoRepository
    ) {
        this.alojamientoRepository = alojamientoRepository;
    }

    /**
     * Obtiene todos los alojamientos registrados.
     *
     * @return lista de alojamientos
     */
    public List<Alojamiento> listarTodos() {
        return alojamientoRepository.findAll();
    }

    /**
     * Busca un alojamiento por su identificador.
     *
     * @param id identificador del alojamiento
     * @return alojamiento encontrado o vacío si no existe
     */
    public Optional<Alojamiento> buscarPorId(Integer id) {
        return alojamientoRepository.findById(id);
    }

    /**
     * Guarda un alojamiento nuevo o actualiza uno existente.
     *
     * @param alojamiento alojamiento que se desea guardar
     * @return alojamiento almacenado
     */
    public Alojamiento guardar(Alojamiento alojamiento) {
        return alojamientoRepository.save(alojamiento);
    }

    /**
     * Elimina un alojamiento mediante su identificador.
     *
     * @param id identificador del alojamiento
     */
    public void eliminar(Integer id) {
        alojamientoRepository.deleteById(id);
    }
}