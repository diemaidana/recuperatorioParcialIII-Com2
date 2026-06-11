package com.utnmdp.recuperatorio.features.socios;

import com.utnmdp.recuperatorio.features.socios.dtos.SocioRequestDTO;
import com.utnmdp.recuperatorio.features.socios.dtos.SocioResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/socios")
@RequiredArgsConstructor
public class SocioController {
    private final SocioService socioService;

    @PostMapping
    public ResponseEntity<SocioResponseDTO> create(@Valid @RequestBody SocioRequestDTO socioRequestDTO) {
        SocioResponseDTO socio = socioService.create(socioRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(socio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        socioService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<SocioResponseDTO>> getAllByNombreOrDni(@RequestParam(required = false) String nombreCompleto,
                                                                      @RequestParam(required = false) String dni) {
        return ResponseEntity.ok(socioService.getAllByNombreDni(nombreCompleto, dni));
    }

    @GetMapping("/premio/{idPremio}")
    public ResponseEntity<List<SocioResponseDTO>> getAllByPremioId(@PathVariable Long idPremio) {
        return ResponseEntity.ok(socioService.getAllByPremioId(idPremio));
    }
}
