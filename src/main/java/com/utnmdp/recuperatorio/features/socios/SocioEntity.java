package com.utnmdp.recuperatorio.features.socios;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "socios")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SocioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_apellido", nullable = false)
    private String nombreApellido;

    @Column(name = "dni", unique = true, nullable = false)
    private String dni;

    @Column(name = "puntos_acumulados", nullable = false)
    private Integer puntosAcumulados;

    @Column(name = "es_socio_vip", nullable = false)
    private Boolean vip;

    @Column(name = "activo", nullable = false)
    private Boolean activo;

    public void descontarPuntos(Integer puntosUtilizados) {
        puntosAcumulados = puntosAcumulados - puntosUtilizados;
    }

    public void devolverPuntos(Integer puntosUtilizados) {
        puntosAcumulados = puntosAcumulados + puntosUtilizados;
    }
}
