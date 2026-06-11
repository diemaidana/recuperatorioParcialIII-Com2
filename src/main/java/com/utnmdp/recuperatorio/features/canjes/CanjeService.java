package com.utnmdp.recuperatorio.features.canjes;

import com.utnmdp.recuperatorio.common.exceptions.RecursoNoEncontradoException;
import com.utnmdp.recuperatorio.common.exceptions.ReglaNegocioException;
import com.utnmdp.recuperatorio.features.canjes.dto.CanjeDevolucionResponseDTO;
import com.utnmdp.recuperatorio.features.canjes.dto.CanjeRequestDTO;
import com.utnmdp.recuperatorio.features.canjes.dto.CanjeResponseDTO;
import com.utnmdp.recuperatorio.features.socios.SocioEntity;
import com.utnmdp.recuperatorio.features.socios.SocioRepository;
import com.utnmdp.recuperatorio.premios.PremioEntity;
import com.utnmdp.recuperatorio.premios.PremioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CanjeService {
    private final CanjeRepository canjeRepository;
    private final CanjeMapper canjeMapper;

    private final PremioRepository premioRepository;
    private final SocioRepository socioRepository;

    @Transactional
    public CanjeResponseDTO create(CanjeRequestDTO request) {
        SocioEntity socio = socioRepository.findById(request.socioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("El socio con id: " + request.socioId() + " no existe."));

        if(!socio.getActivo())
            throw new ReglaNegocioException("El socio no esta activo.");

//        SocioEntity socio = socioRepository.findByIdAndActivo(request.socioId(), Boolean.TRUE)
//                .orElseThrow(() -> new RecursoNoEncontradoException("El socio con id " + request.socioId() + " no existe o no esta activo."));

        PremioEntity premio = premioRepository.findById(request.premioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("El premio con id: " + request.premioId() + " no existe."));

        if(premio.getStock() == 0)
            throw new ReglaNegocioException("No hay stock del premio solicitado.");

//        PremioEntity premio = premioRepository.findByIdAndStockGreaterThan(request.premioId(), 0)
//                .orElseThrow(() -> new RecursoNoEncontradoException("El premio con id: " + request.premioId() + " no existe o no hay stock disponible."));

        if(socio.getPuntosAcumulados() < premio.getPuntosBase())
            throw new ReglaNegocioException("El socio no tiene puntos suficientes.");

        Integer puntosCanje = calcularPuntosCanje(socio, premio.getPuntosBase());

        CanjeEntity canje = new CanjeEntity();
        canje.setCodigo(UUID.randomUUID());
        canje.setEstado(EstadoCanje.PENDIENTE);
        canje.setPuntosUtilizados(puntosCanje);
        canje.setSocio(socio);
        canje.setPremio(premio);

        return canjeMapper.toDto(canjeRepository.save(canje));
    }

    private Integer calcularPuntosCanje(SocioEntity socio, Integer puntosBase) {
        if(socio.getPuntosAcumulados() < puntosBase * 0.8 || socio.getPuntosAcumulados() < puntosBase)
            throw new ReglaNegocioException("El socio no tiene los puntos suficientes.");

        if(socio.getVip())
            return Math.toIntExact(Math.round(puntosBase * 0.8));

        return puntosBase;
    }

    @Transactional
    public CanjeResponseDTO entregar(Long id) {
        CanjeEntity canje = findCanje(id);

        if(canje.getEstado() != EstadoCanje.PENDIENTE)
            throw new ReglaNegocioException("El canje se encuentra ENTREGADO o CANCELADO.");

        PremioEntity premio = canje.getPremio();

        SocioEntity socio = canje.getSocio();

        return canjeMapper.toDto(realizarCanje(canje, socio, premio));
    }

    private CanjeEntity findCanje(Long id) {
        return canjeRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El canje con id: " + id + " no existe."));
    }

    private CanjeEntity realizarCanje(CanjeEntity canje, SocioEntity socio, PremioEntity premio) {
        socio.setPuntosAcumulados(socio.getPuntosAcumulados() - canje.getPuntosUtilizados());
        //socio.descontarPuntos(canje.getPuntosUtilizados());

        premio.setStock(premio.getStock() - 1);
        //premio.disminuirStock();

        canje.setEstado(EstadoCanje.ENTREGADO);
        return canje;
    }

    @Transactional
    public CanjeDevolucionResponseDTO cancelar(Long id) {
        CanjeEntity canje = findCanje(id);

        if(canje.getEstado() == EstadoCanje.CANCELADO)
            throw new ReglaNegocioException("El canje con id: " + id + " ya fue cancelado.");

        if(canje.getEstado() == EstadoCanje.PENDIENTE){
            canje.setEstado(EstadoCanje.CANCELADO);
            return canjeMapper.toDevolucionDto(canje, canje.getPuntosUtilizados());
        }

        SocioEntity socio = canje.getSocio();

        if(socio.getVip()) {
            return devolucionVip(canje, socio);
        }

        return devolucionRegular(canje, socio);
    }

    private CanjeDevolucionResponseDTO devolucionRegular(CanjeEntity canje, SocioEntity socio) {
        Integer puntosDevolucion = Math.toIntExact(Math.round(canje.getPuntosUtilizados() * 0.75));

        socio.setPuntosAcumulados(socio.getPuntosAcumulados() + puntosDevolucion);
        //socio.devolverPuntos(puntosDevolucion);

        canje.setEstado(EstadoCanje.CANCELADO);

        return canjeMapper.toDevolucionDto(canje, puntosDevolucion);
    }

    private CanjeDevolucionResponseDTO devolucionVip(CanjeEntity canje, SocioEntity socio) {
        socio.setPuntosAcumulados(socio.getPuntosAcumulados() + canje.getPuntosUtilizados());
        //socio.devolverPuntos(canje.getPuntosUtilizados());

        canje.setEstado(EstadoCanje.CANCELADO);

        return canjeMapper.toDevolucionDto(canje, canje.getPuntosUtilizados());
    }
}
