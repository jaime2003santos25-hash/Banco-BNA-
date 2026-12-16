package br.com.escola.bancaria.controller;

import br.com.escola.bancaria.dto.TransferenciaRequest;
import br.com.escola.bancaria.dto.TransferenciaResponse;
import br.com.escola.bancaria.service.TransferenciaService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transferencias")
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    public TransferenciaController(TransferenciaService transferenciaService) {
        this.transferenciaService = transferenciaService;
    }

    @PostMapping
    public ResponseEntity<TransferenciaResponse> transferir(
            @Valid @RequestBody TransferenciaRequest request) {

        TransferenciaResponse resposta =
            transferenciaService.transferir(request);

        return ResponseEntity.ok(resposta);
    }
}