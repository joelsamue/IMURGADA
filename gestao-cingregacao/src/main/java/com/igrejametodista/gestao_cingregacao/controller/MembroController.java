package com.igrejametodista.gestao_cingregacao.controller;

import com.igrejametodista.gestao_cingregacao.dto.membro.MembroRequest;
import com.igrejametodista.gestao_cingregacao.dto.membro.MembroResponse;
import com.igrejametodista.gestao_cingregacao.model.Membro;
import com.igrejametodista.gestao_cingregacao.service.MembroService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;



@RestController
@RequestMapping("api/membros")
public class MembroController 
{
    private final MembroService membroService;
    public MembroController (MembroService membroService)
    {
        this.membroService = membroService;
    }

    @PostMapping
    public ResponseEntity <MembroResponse> criar (
        @Valid @RequestBody MembroRequest request
    ){
        MembroResponse response = membroService.criar(request);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    @GetMapping("/buscar")
    public ResponseEntity <List<MembroResponse>> buscarPorNome(
        @RequestParam String nome
    ){
        return ResponseEntity.ok(
            membroService.buscarPorNome(nome)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembroResponse> buscarPorId (
        @PathVariable UUID id
    ){
        return ResponseEntity.ok(
            membroService.buscarPorId(id)
        );
    }
        
    @PutMapping("/{id}")
    public ResponseEntity<MembroResponse> atualizar (
        @PathVariable UUID id,
        @Valid @RequestBody MembroRequest request
    ){
        return ResponseEntity.ok(
            membroService.atualizar(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
        @PathVariable UUID id
    ){
        membroService.eliminar(id);
        
        return ResponseEntity.noContent().build();
    }
}
