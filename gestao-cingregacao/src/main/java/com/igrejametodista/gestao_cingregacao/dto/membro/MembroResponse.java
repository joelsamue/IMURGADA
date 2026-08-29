package com.igrejametodista.gestao_cingregacao.dto.membro;

import com.igrejametodista.gestao_cingregacao.model.Categoria;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record MembroResponse
(
    UUID id,

    String nomeCompleto,

    LocalDate dataNascimento,

    String genero,

    String morada,

    String telefone,

    String email,

    String estadoCivil,

    String bilheteIdentidade,

    String fotoUrl,

    Boolean batizado,

    LocalDate dataBatismo,

    Boolean membroEfetivo,

    LocalDate dataIngresso,

    Categoria categoria,

    String classePertencente,

    UUID classeCelulaId,

    LocalDateTime criadoEm
    
) {

}