package com.globalsolution.upskilling.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade TrilhaDeAprendizagem - Representa trilhas de conhecimento
 * focadas em competências do futuro do trabalho.
 *
 * Cada trilha está alinhada aos ODS (Objetivos de Desenvolvimento Sustentável):
 * - ODS 4: Educação de qualidade
 * - ODS 8: Trabalho decente e crescimento econômico
 * - ODS 9: Indústria, inovação e infraestrutura
 * - ODS 10: Redução das desigualdades
 */
@Entity
@Table(name = "trilhas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrilhaDeAprendizagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Título é obrigatório")
    @Size(min = 5, max = 150, message = "Título deve ter entre 5 e 150 caracteres")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 10, max = 1000, message = "Descrição deve ter entre 10 e 1000 caracteres")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @NotBlank(message = "Categoria é obrigatória")
    @Size(max = 100, message = "Categoria deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String categoria;

    @NotBlank(message = "Nível de dificuldade é obrigatório")
    @Pattern(regexp = "INICIANTE|INTERMEDIÁRIO|INTERMEDIARIO|AVANÇADO|AVANCADO",
            message = "Nível deve ser: INICIANTE, INTERMEDIÁRIO ou AVANÇADO")
    @Column(name = "nivel_dificuldade", nullable = false, length = 50)
    private String nivelDificuldade;

    @NotNull(message = "Carga horária é obrigatória")
    @Min(value = 1, message = "Carga horária deve ser no mínimo 1 hora")
    @Max(value = 500, message = "Carga horária deve ser no máximo 500 horas")
    @Column(name = "carga_horaria", nullable = false)
    private Integer cargaHoraria;

    @Size(max = 100, message = "ODS relacionado deve ter no máximo 100 caracteres")
    @Column(name = "ods_relacionado", length = 100)
    private String odsRelacionado;

    @Column(name = "certificado_disponivel")
    @Builder.Default
    private Boolean certificadoDisponivel = true;

    @Column(name = "data_criacao", updatable = false)
    private LocalDateTime dataCriacao;

    @Column(nullable = false)
    @Builder.Default
    private Boolean ativa = true;

    @ManyToMany
    @JoinTable(
            name = "trilha_competencia",
            joinColumns = @JoinColumn(name = "trilha_id"),
            inverseJoinColumns = @JoinColumn(name = "competencia_id")
    )
    @Builder.Default
    private List<Competencia> competencias = new ArrayList<>();

    @OneToMany(mappedBy = "trilha", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Matricula> matriculas = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.dataCriacao = LocalDateTime.now();
        if (this.ativa == null) {
            this.ativa = true;
        }
        if (this.certificadoDisponivel == null) {
            this.certificadoDisponivel = true;
        }
    }

    // Métodos de domínio
    public void adicionarCompetencia(Competencia competencia) {
        this.competencias.add(competencia);
        competencia.getTrilhas().add(this);
    }

    public void removerCompetencia(Competencia competencia) {
        this.competencias.remove(competencia);
        competencia.getTrilhas().remove(this);
    }

    public int getNumeroInscritos() {
        return this.matriculas.size();
    }

    public boolean isDisponivel() {
        return this.ativa != null && this.ativa;
    }
}
