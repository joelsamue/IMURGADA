package com.igrejametodista.gestao_cingregacao.dto.membro;
import com.igrejametodista.gestao_cingregacao.model.Categoria;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.UUID;

public record MembroRequest (
    @NotBlank(message = "O nome completo é obrigatório")
    @Size(
        min = 3,
        max = 200,
        message = "O nome deve ter entre 3 a 200 caracteres"
    )
    String nomeCompleto,

    @Past(message = "A data de nascimento deve estar no passado")
    LocalDate dataNascimento,

    @Size(max = 20, message = "O género deve ter no máximo 20 caracteres")
    String genero,

    String morada,

    @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
    String telefone,

    @Email(message = "Email inválido")
    @Size(max = 50, message = "O email deve ter no máximo 50 caracteres")
    String email,

    @Size(max = 20, message = "O estado civil deve ter no máximo 20 caracteres")
    String estadoCivil,

    @Size(max = 50, message = "O bilhete de identidade deve ter no máximo 50 caracteres")
    String bilheteIdentidade,

    String fotoUrl,

    Boolean batizado,

    LocalDate dataBatismo,

    Boolean membroEfetivo,

    LocalDate dataIngresso,

    Categoria categoria,

    @Size(max = 200, message = "A classe pertecente deve ter no máximo 200 caracteres")
    String classePertencente,

    UUID classeCelulaId

)
{
    
}
