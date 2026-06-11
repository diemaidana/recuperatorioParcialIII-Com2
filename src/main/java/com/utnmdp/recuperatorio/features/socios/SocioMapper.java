package com.utnmdp.recuperatorio.features.socios;

import com.utnmdp.recuperatorio.features.socios.dtos.SocioRequestDTO;
import com.utnmdp.recuperatorio.features.socios.dtos.SocioResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SocioMapper {
    SocioEntity toEntity(SocioRequestDTO socioRequestDTO);

    SocioResponseDTO toDto(SocioEntity socio);
}
