package com.globalsolution.upskilling.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Competencia - Representa as competências do futuro
 * (hard skills e soft skills) necessárias para o mercado de trabalho de 2030+.
 *
 * Exemplos:
 * - Hard Skills: IA, Análise de Dados, Cloud Computing, Cibersegurança
 * - Soft Skills: Pensamento Crítico, Inteligência Emocional, Adaptabilidade
 */
@Entity
@Table(name = "competencias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Competencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da competência é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @NotBlank(message = "Tipo é obrigatório")
    @Pattern(regexp = "HARD_SKILL|SOFT_SKILL", message = "Tipo deve ser HARD_SKILL ou SOFT_SKILL")
    @Column(nullable = false, length = 50)
    private String tipo;

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Pattern(regexp = "CRÍTICA|CRITICA|ALTA|MÉDIA|MEDIA|BAIXA",
            message = "Relevância deve ser: CRÍTICA, ALTA, MÉDIA ou BAIXA")
    @Column(name = "relevancia_2030", length = 50)
    private String relevancia2030;

    @ManyToMany(mappedBy = "competencias")
    @Builder.Default
    private List<TrilhaDeAprendizagem> trilhas = new ArrayList<>();

    // Métodos de domínio
    public boolean isCritica() {
        return "CRÍTICA".equalsIgnoreCase(this.relevancia2030) ||
               "CRITICA".equalsIgnoreCase(this.relevancia2030);
    }

    public boolean isHardSkill() {
        return "HARD_SKILL".equals(this.tipo);
    }

    public boolean isSoftSkill() {
        return "SOFT_SKILL".equals(this.tipo);
    }
}
