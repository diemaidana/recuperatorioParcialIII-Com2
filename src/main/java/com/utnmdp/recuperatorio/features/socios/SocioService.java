package com.utnmdp.recuperatorio.features.socios;

import com.utnmdp.recuperatorio.common.exceptions.RecursoExistenteException;
import com.utnmdp.recuperatorio.common.exceptions.RecursoNoEncontradoException;
import com.utnmdp.recuperatorio.common.exceptions.ReglaNegocioException;
import com.utnmdp.recuperatorio.features.canjes.CanjeRepository;
import com.utnmdp.recuperatorio.features.canjes.EstadoCanje;
import com.utnmdp.recuperatorio.features.socios.dtos.SocioRequestDTO;
import com.utnmdp.recuperatorio.features.socios.dtos.SocioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SocioService {
    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    private final CanjeRepository canjeRepository;

    @Transactional
    public SocioResponseDTO create(SocioRequestDTO socioRequestDTO) {
        if(socioRepository.existsByDni(socioRequestDTO.dni()))
            throw new RecursoExistenteException("El socio con dni: " + socioRequestDTO.dni() + " ya existe.");

        SocioEntity socio = socioMapper.toEntity(socioRequestDTO);

        socio.setActivo(true);
        socio.setVip(false);

        return socioMapper.toDto(socioRepository.save(socio));
    }

    @Transactional
    public void delete(Long id) {
        SocioEntity socio = socioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El socio con id: " + id + " no existe."));

        if(!socio.getActivo())
            throw new ReglaNegocioException("El socio con id: " + id + "ya se encuentra dado de baja.");

        if(canjeRepository.existsBySocioIdAndEstado(id, EstadoCanje.PENDIENTE))
            throw new ReglaNegocioException("No se puede dar de baja un socio que tiene canjes pendientes.");

        socio.setActivo(false);
    }

    public List<SocioResponseDTO> getAllByNombreDni(String nombreApellido, String dni) {
        if(nombreApellido != null && dni != null)
            return socioRepository.findAllByNombreApellidoAndDni(nombreApellido, dni)
                    .stream()
                    .map(socioMapper::toDto)
                    .toList();

        if(nombreApellido != null)
            return socioRepository.findAllByNombreApellido(nombreApellido)
                    .stream()
                    .map(socioMapper::toDto)
                    .toList();

        if(dni != null)
            return socioRepository.findAllByDni(dni)
                    .stream()
                    .map(socioMapper::toDto)
                    .toList();

        return socioRepository.findAll()
                .stream()
                .map(socioMapper::toDto)
                .toList();
    }

    public List<SocioResponseDTO> getAllByPremioId(Long premioId) {
//        return canjeRepository.findAllByPremioId(premioId)
//                .stream()
//                .distinct()
//                .map(CanjeEntity::getSocio)
//                .map(socioMapper::toDto)
//                .toList();

        return canjeRepository.findAllSociosByPremioId(premioId)
                .stream()
                .map(socioMapper::toDto)
                .toList();
    }
}
