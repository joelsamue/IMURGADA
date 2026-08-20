package com.igrejametodista.gestao_cingregacao.repository;

import com.igrejametodista.gestao_cingregacao.model.Categoria;
import com.igrejametodista.gestao_cingregacao.model.Membro;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class MembroRepositoryTest
{
    @Autowired
    private MembroRepository membroRepository;

    @Test
    void deveSalvarEMostrarMembro()
    {
        Membro membro = new Membro();
        membro.setNomeCompleto("Joel Samuel");
        membro.setCategoria(Categoria.MEMBRO_EFETIVO);
        membro.setBatizado(true);
        membro.setMembroEfetivo(true);
        Membro salvo = membroRepository.save(membro);
        assertThat(salvo.getId()).isNotNull(); 
        assertThat(salvo.getNomeCompleto()).isEqualTo("Joel Samuel");
        
    }
}
