package com.globalsolution.upskilling.dto;

import com.globalsolution.upskilling.model.TrilhaDeAprendizagem;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO para transferência de dados de TrilhaDeAprendizagem.
 * Utilizado em requisições e respostas da API.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrilhaDTO {

    private Long id;

    @NotBlank(message = "Título é obrigatório")
    @Size(min = 5, max = 150, message = "Título deve ter entre 5 e 150 caracteres")
    private String titulo;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 10, max = 1000, message = "Descrição deve ter entre 10 e 1000 caracteres")
    private String descricao;

    @NotBlank(message = "Categoria é obrigatória")
    private String categoria;

    @NotBlank(message = "Nível de dificuldade é obrigatório")
    @Pattern(regexp = "INICIANTE|INTERMEDIÁRIO|INTERMEDIARIO|AVANÇADO|AVANCADO",
            message = "Nível deve ser: INICIANTE, INTERMEDIÁRIO ou AVANÇADO")
    private String nivelDificuldade;

    @NotNull(message = "Carga horária é obrigatória")
    @Min(value = 1, message = "Carga horária deve ser no mínimo 1 hora")
    @Max(value = 500, message = "Carga horária deve ser no máximo 500 horas")
    private Integer cargaHoraria;

    private String odsRelacionado;

    private Boolean certificadoDisponivel;

    private LocalDateTime dataCriacao;

    private Boolean ativa;

    private Integer numeroInscritos;

    /**
     * Converte DTO para entidade TrilhaDeAprendizagem.
     */
    public TrilhaDeAprendizagem toEntity() {
        return TrilhaDeAprendizagem.builder()
                .id(this.id)
                .titulo(this.titulo)
                .descricao(this.descricao)
                .categoria(this.categoria)
                .nivelDificuldade(this.nivelDificuldade)
                .cargaHoraria(this.cargaHoraria)
                .odsRelacionado(this.odsRelacionado)
                .certificadoDisponivel(this.certificadoDisponivel)
                .dataCriacao(this.dataCriacao)
                .ativa(this.ativa)
                .build();
    }

    /**
     * Converte entidade TrilhaDeAprendizagem para DTO.
     */
    public static TrilhaDTO fromEntity(TrilhaDeAprendizagem trilha) {
        return TrilhaDTO.builder()
                .id(trilha.getId())
                .titulo(trilha.getTitulo())
                .descricao(trilha.getDescricao())
                .categoria(trilha.getCategoria())
                .nivelDificuldade(trilha.getNivelDificuldade())
                .cargaHoraria(trilha.getCargaHoraria())
                .odsRelacionado(trilha.getOdsRelacionado())
                .certificadoDisponivel(trilha.getCertificadoDisponivel())
                .dataCriacao(trilha.getDataCriacao())
                .ativa(trilha.getAtiva())
                .numeroInscritos(trilha.getNumeroInscritos())
                .build();
    }
}
