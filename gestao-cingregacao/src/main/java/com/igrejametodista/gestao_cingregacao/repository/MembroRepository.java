package com.igrejametodista.gestao_cingregacao.repository;

import com.igrejametodista.gestao_cingregacao.model.Categoria;
import com.igrejametodista.gestao_cingregacao.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
import java.util.List;

public interface MembroRepository extends JpaRepository<Membro, UUID> 
{

    List<Membro>findByNomeCompletoContainingIgnoreCase(String nome);
    
    List <Membro>findByCategoria(Categoria categoria); 

    List<Membro>findByBatizadoTrue();
    
    List<Membro>findByMembroEfetivoTrue();

}