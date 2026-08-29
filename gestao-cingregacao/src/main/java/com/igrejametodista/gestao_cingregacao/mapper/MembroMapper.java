package com.igrejametodista.gestao_cingregacao.mapper;

import org.springframework.stereotype.Component;

import com.igrejametodista.gestao_cingregacao.dto.membro.MembroRequest;
import com.igrejametodista.gestao_cingregacao.dto.membro.MembroResponse;
import com.igrejametodista.gestao_cingregacao.model.Membro;
import org.springframework.stereotype.Component;

@Component
public class MembroMapper 
{
    public Membro toEntity(MembroRequest request)
    {
        Membro membro = new Membro();
        membro.setNomeCompleto(request.nomeCompleto());
        membro.setDataNascimento(request.dataNascimento());
        membro.setGenero(request.genero());
        membro.setMorada(request.morada());
        membro.setTelefone(request.telefone());
        membro.setEmail(request.email());
        membro.setEstadoCivil(request.estadoCivil());
        membro.setBilheteIdentidade(request.bilheteIdentidade());
        membro.setFotoUrl(request.fotoUrl());
        membro.setBatizado(request.batizado());
        membro.setDataBatismo(request.dataBatismo());
        membro.setMembroEfetivo(request.membroEfetivo());
        membro.setDataIngresso(request.dataIngresso());
        membro.setCategoria(request.categoria());
        membro.setClassePertencente(request.classePertencente());
        membro.setClasseCelulaId(request.classeCelulaId());

        return membro;
    }

    public MembroResponse toResponse(Membro membro)
    {
        return new MembroResponse
        (
            membro.getId(),
            membro.getNomeCompleto(),
            membro.getDataNascimento(),
            membro.getGenero(),
            membro.getMorada(),
            membro.getTelefone(),
            membro.getEmail(),
            membro.getEstadoCivil(),
            membro.getBilheteIdentidade(),
            membro.getFotoUrl(),
            membro.getBatizado(),
            membro.getDataBatismo(),
            membro.getMembroEfetivo(),
            membro.getDataIngresso(),
            membro.getCategoria(),
            membro.getClassePertencente(),
            membro.getClasseCelulaId(),
            membro.getCriadoEm()
        );
    }
}
