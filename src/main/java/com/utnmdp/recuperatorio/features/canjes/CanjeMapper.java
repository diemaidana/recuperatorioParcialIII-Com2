package com.utnmdp.recuperatorio.features.canjes;

import com.utnmdp.recuperatorio.features.canjes.dto.CanjeDevolucionResponseDTO;
import com.utnmdp.recuperatorio.features.canjes.dto.CanjeResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CanjeMapper {

    @Mapping(target = "nombreSocio", source = "canje.socio.nombreApellido")
    @Mapping(target = "nombrePremio", source = "canje.premio.nombre")
    CanjeResponseDTO toDto(CanjeEntity canje);

    @Mapping(target = "nombreSocio", source = "canje.socio.nombreApellido")
    @Mapping(target = "nombrePremio", source = "canje.premio.nombre")
    @Mapping(target = "puntosDevueltos", source = "puntos")
    CanjeDevolucionResponseDTO toDevolucionDto(CanjeEntity canje, Integer puntos);
}
