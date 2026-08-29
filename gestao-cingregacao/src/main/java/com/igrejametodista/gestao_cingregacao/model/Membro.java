package com.igrejametodista.gestao_cingregacao.model;

import com.igrejametodista.gestao_cingregacao.model.Categoria;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "membros")
@Getter
@Setter

public class Membro 
{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(name = "nome_completo", nullable = false, length = 150)
    private String nomeCompleto;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;

    @Column(name = "genero", nullable = false, length = 20)
    private String genero;
    
    @Column(name = "morada",columnDefinition = "TEXT")
    private String morada;

    @Column(name = "telefone", length = 20)
    private String telefone;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "estado_civil", nullable = false,length = 20)
    private String estadoCivil;

    @Column(name = "bilhete_identidade", nullable = false, length = 50)
    private String bilheteIdentidade;

    @Column(name = "foto_url", columnDefinition = "TEXT")
    private String fotoUrl;

    @Column(nullable = false)
    private Boolean batizado = false;

    @Column(name = "data_batismo")
    private LocalDate dataBatismo;

    @Column(nullable = false)
    private Boolean membroEfetivo = false;

    @Column(name = "data_ingresso")
    private LocalDate dataIngresso;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Categoria categoria;

    @Column(name = "classe_pertencente", length = 200)
    private String classePertencente;

    @Column(name = "classe_celula_id")
    private UUID classeCelulaId;

    @Column(name = "criado_em", nullable = false)
    private LocalDateTime criadoEm;

    @PrePersist 
    protected void onCreate()
    {
        criadoEm = LocalDateTime.now();
    }

}
