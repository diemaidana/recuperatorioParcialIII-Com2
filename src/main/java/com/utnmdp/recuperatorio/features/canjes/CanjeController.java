package com.utnmdp.recuperatorio.features.canjes;

import com.utnmdp.recuperatorio.features.canjes.dto.CanjeDevolucionResponseDTO;
import com.utnmdp.recuperatorio.features.canjes.dto.CanjeRequestDTO;
import com.utnmdp.recuperatorio.features.canjes.dto.CanjeResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/canjes")
@RequiredArgsConstructor
public class CanjeController {
    private final CanjeService canjeService;

    @PostMapping
    public ResponseEntity<CanjeResponseDTO> create(@Valid @RequestBody CanjeRequestDTO request) {
        CanjeResponseDTO canje = canjeService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(canje);
    }

    @PostMapping("/{id}/entregar")
    public ResponseEntity<CanjeResponseDTO> entregarCanje(@PathVariable Long id) {
        return ResponseEntity.ok(canjeService.entregar(id));
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<CanjeDevolucionResponseDTO> cancelarCanje(@PathVariable Long id) {
        return ResponseEntity.ok(canjeService.cancelar(id));
    }
}
