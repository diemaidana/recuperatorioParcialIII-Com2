package com.utnmdp.recuperatorio.premios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PremioRepository extends JpaRepository<PremioEntity, Long> {
    Optional<PremioEntity> findByIdAndStockGreaterThan(Long id, Integer stock);
}
