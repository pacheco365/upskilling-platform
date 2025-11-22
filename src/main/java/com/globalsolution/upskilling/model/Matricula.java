package com.globalsolution.upskilling.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entidade Matricula - Representa a inscrição de um usuário em uma trilha.
 * Permite acompanhar o progresso e status de conclusão.
 */
@Entity
@Table(name = "matriculas",
       uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "trilha_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trilha_id", nullable = false)
    private TrilhaDeAprendizagem trilha;

    @Column(name = "data_matricula", updatable = false)
    private LocalDateTime dataMatricula;

    @Min(value = 0, message = "Progresso não pode ser negativo")
    @Max(value = 100, message = "Progresso não pode ser maior que 100")
    @Column(nullable = false)
    @Builder.Default
    private Integer progresso = 0;

    @NotBlank(message = "Status é obrigatório")
    @Pattern(regexp = "EM_ANDAMENTO|CONCLUÍDO|CONCLUIDO|CANCELADO",
            message = "Status deve ser: EM_ANDAMENTO, CONCLUÍDO ou CANCELADO")
    @Column(length = 50)
    @Builder.Default
    private String status = "EM_ANDAMENTO";

    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;

    @PrePersist
    protected void onCreate() {
        this.dataMatricula = LocalDateTime.now();
        if (this.progresso == null) {
            this.progresso = 0;
        }
        if (this.status == null) {
            this.status = "EM_ANDAMENTO";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        if (this.progresso >= 100 && !isConcluido()) {
            this.status = "CONCLUÍDO";
            this.dataConclusao = LocalDateTime.now();
        }
    }

    // Métodos de domínio
    public void atualizarProgresso(Integer novoProgresso) {
        if (novoProgresso < 0 || novoProgresso > 100) {
            throw new IllegalArgumentException("Progresso deve estar entre 0 e 100");
        }
        this.progresso = novoProgresso;
        if (novoProgresso >= 100) {
            concluir();
        }
    }

    public void concluir() {
        this.status = "CONCLUÍDO";
        this.progresso = 100;
        this.dataConclusao = LocalDateTime.now();
    }

    public void cancelar() {
        this.status = "CANCELADO";
    }

    public boolean isConcluido() {
        return "CONCLUÍDO".equals(this.status) || "CONCLUIDO".equals(this.status);
    }

    public boolean isEmAndamento() {
        return "EM_ANDAMENTO".equals(this.status);
    }
}
