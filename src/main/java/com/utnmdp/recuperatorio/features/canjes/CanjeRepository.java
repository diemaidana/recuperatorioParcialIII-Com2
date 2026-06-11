package com.utnmdp.recuperatorio.features.canjes;

import com.utnmdp.recuperatorio.features.socios.SocioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CanjeRepository extends JpaRepository<CanjeEntity, Long> {
    Boolean existsBySocioIdAndEstado(Long socioId, EstadoCanje estado);

    List<CanjeEntity> findAllByPremioId(Long premioId);

    @Query("SELECT DISTINCT c.socio FROM CanjeEntity c WHERE c.premio.id = :premioId")
    List<SocioEntity> findAllSociosByPremioId(Long premioId);
}
