package com.utnmdp.recuperatorio.features.canjes;

import com.utnmdp.recuperatorio.features.socios.SocioEntity;
import com.utnmdp.recuperatorio.premios.PremioEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "canjes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CanjeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_canje", unique = true, nullable = false)
    private UUID codigo;

    @Column(name = "puntos_utilizados", nullable = false)
    private Integer puntosUtilizados;

    @Column(name = "estado", nullable = false)
    private EstadoCanje estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_socio", nullable = false)
    private SocioEntity socio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_premio", nullable = false)
    private PremioEntity premio;
}
