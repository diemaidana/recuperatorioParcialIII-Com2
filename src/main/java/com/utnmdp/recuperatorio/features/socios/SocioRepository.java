package com.utnmdp.recuperatorio.features.socios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SocioRepository extends JpaRepository<SocioEntity, Long> {
    Boolean existsByDni(String dni);

    List<SocioEntity> findAllByNombreApellidoAndDni(String nombreApellido, String dni);

    List<SocioEntity> findAllByNombreApellido(String nombreApellido);

    List<SocioEntity> findAllByDni(String dni);

    Optional<SocioEntity> findByIdAndActivo(Long id, Boolean activo);
}
