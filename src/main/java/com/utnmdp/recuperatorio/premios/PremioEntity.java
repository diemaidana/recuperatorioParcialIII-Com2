package com.utnmdp.recuperatorio.premios;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "premios")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class PremioEntity {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_premio")
    private String nombre;

    @Column(name = "puntos_base")
    private Integer puntosBase;

    @Column(name = "stock_unidades")
    private Integer stock;

    public void disminuirStock() {
        stock--;
    }
}
