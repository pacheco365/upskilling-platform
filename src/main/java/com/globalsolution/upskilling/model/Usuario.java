package com.globalsolution.upskilling.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Usuario - Representa os usuários da plataforma
 * que buscam upskilling/reskilling para o futuro do trabalho.
 *
 * Conecta-se aos ODS:
 * - ODS 4: Educação de qualidade e aprendizagem ao longo da vida
 * - ODS 8: Promover o trabalho decente através da qualificação
 * - ODS 10: Redução das desigualdades através do acesso à educação
 */
@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email deve ser válido")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank(message = "CPF é obrigatório")
    @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF deve estar no formato XXX.XXX.XXX-XX")
    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    @Pattern(regexp = "\\(\\d{2}\\) \\d{4,5}-\\d{4}", message = "Telefone deve estar no formato (XX) XXXXX-XXXX")
    @Column(length = 20)
    private String telefone;

    @Size(max = 100, message = "Área de interesse deve ter no máximo 100 caracteres")
    @Column(name = "area_interesse", length = 100)
    private String areaInteresse;

    @Size(max = 50, message = "Nível de experiência deve ter no máximo 50 caracteres")
    @Column(name = "nivel_experiencia", length = 50)
    private String nivelExperiencia;

    @Size(max = 255, message = "Objetivo de aprendizagem deve ter no máximo 255 caracteres")
    @Column(name = "objetivo_aprendizagem", length = 255)
    private String objetivoAprendizagem;

    @Column(name = "data_cadastro", updatable = false)
    private LocalDateTime dataCadastro;

    @Column(nullable = false)
    @Builder.Default
    private Boolean ativo = true;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Matricula> matriculas = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.dataCadastro = LocalDateTime.now();
        if (this.ativo == null) {
            this.ativo = true;
        }
    }

    // Método de domínio para inscrição em trilha
    public void inscreverEmTrilha(TrilhaDeAprendizagem trilha) {
        Matricula matricula = Matricula.builder()
                .usuario(this)
                .trilha(trilha)
                .progresso(0)
                .status("EM_ANDAMENTO")
                .dataMatricula(LocalDateTime.now())
                .build();
        this.matriculas.add(matricula);
        trilha.getMatriculas().add(matricula);
    }
}
