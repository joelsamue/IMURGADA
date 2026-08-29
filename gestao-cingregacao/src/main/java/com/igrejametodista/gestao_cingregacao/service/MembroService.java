package com.igrejametodista.gestao_cingregacao.service;

import com.igrejametodista.gestao_cingregacao.dto.membro.MembroRequest;
import com.igrejametodista.gestao_cingregacao.dto.membro.MembroResponse;
import com.igrejametodista.gestao_cingregacao.mapper.MembroMapper;
import com.igrejametodista.gestao_cingregacao.model.Membro;
import com.igrejametodista.gestao_cingregacao.repository.MembroRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class MembroService {
    private final MembroRepository membroRepository;
    private final MembroMapper membroMapper;

    public MembroService(
            MembroRepository membroRepository,
            MembroMapper membroMapper

    ) {
        this.membroRepository = membroRepository;
        this.membroMapper = membroMapper;
    }

    public MembroResponse criar(MembroRequest request) {
        Membro membro = membroMapper.toEntity(request);
        Membro salvo = membroRepository.save(membro);

        return membroMapper.toResponse(salvo);
    }

    public List<MembroResponse> listarTodos() {
        return membroRepository.findAll()
                .stream()
                .map(membroMapper::toResponse)
                .toList();
    }

    public MembroResponse buscarPorId(UUID id) {
        Membro membro = membroRepository.findById(id)

                .orElseThrow(() -> new RuntimeException("Membro não encontrado"));
        return membroMapper.toResponse(membro);
    }

    public MembroResponse atualizar(
            UUID id,
            MembroRequest request) {
        Membro membro = membroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membro não encontrado"));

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

        Membro atualizado = membroRepository.save(membro);

        return membroMapper.toResponse(atualizado);

    }

    public void eliminar(UUID id) {
        if (!membroRepository.existsById(id)) {
            throw new RuntimeException("Membro não encontrado");
        }
        membroRepository.deleteById(id);
    }

    public List<MembroResponse> buscarPorNome(String nome) {
        return membroRepository
                .findByNomeCompletoContainingIgnoreCase(nome)
                .stream()
                .map(membroMapper::toResponse)
                .toList();
    }

}
