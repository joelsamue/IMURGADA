package com.igrejametodista.gestao_cingregacao.dto.membro;

import com.igrejametodista.gestao_cingregacao.model.Categoria;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class MembroRequestValidationTest {
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();

    }

    @AfterAll
    static void tearDown() {
        validatorFactory.close();
    }

    @Test
    void deveRejeitarNomeVazio() 
    {
        MembroRequest request = new MembroRequest
        (
            "",
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            false,
            null,
            Categoria.MEMBRO_EFETIVO,
            null,
            null
        );
        

        Set<?> violations = validator.validate(request);
        assertThat(violations).isNotEmpty();

    }

    @Test
    void deveAceitarNomeValido() 
    {
        MembroRequest request = new MembroRequest
        (
            "Joel Samuel",
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            false,
            null,
            Categoria.MEMBRO_EFETIVO,
            null,
            null
        );

        Set<?> violations = validator.validate(request);
        assertThat(violations).isEmpty();

    }
}
