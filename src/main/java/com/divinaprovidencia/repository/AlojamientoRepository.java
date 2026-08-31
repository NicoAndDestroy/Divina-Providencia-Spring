package com.divinaprovidencia.repository;

import com.divinaprovidencia.model.Alojamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado del acceso a datos
 * de la entidad Alojamiento.
 *
 * JpaRepository proporciona las operaciones
 * CRUD básicas sin necesidad de escribir SQL manualmente.
 */
@Repository
public interface AlojamientoRepository
        extends JpaRepository<Alojamiento, Integer> {

}