package com.globalsolution.upskilling.dto;

import com.globalsolution.upskilling.model.Usuario;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO para transferência de dados de Usuario.
 * Utilizado em requisições e respostas da API.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDTO {

    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    private String nome;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email deve ser válido")
    private String email;

    @NotBlank(message = "CPF é obrigatório")
    @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}",
            message = "CPF deve estar no formato XXX.XXX.XXX-XX")
    private String cpf;

    @Pattern(regexp = "\\(\\d{2}\\) \\d{4,5}-\\d{4}",
            message = "Telefone deve estar no formato (XX) XXXXX-XXXX")
    private String telefone;

    private String areaInteresse;

    private String nivelExperiencia;

    @Size(max = 255, message = "Objetivo deve ter no máximo 255 caracteres")
    private String objetivoAprendizagem;

    private LocalDateTime dataCadastro;

    private Boolean ativo;

    /**
     * Converte DTO para entidade Usuario.
     */
    public Usuario toEntity() {
        return Usuario.builder()
                .id(this.id)
                .nome(this.nome)
                .email(this.email)
                .cpf(this.cpf)
                .telefone(this.telefone)
                .areaInteresse(this.areaInteresse)
                .nivelExperiencia(this.nivelExperiencia)
                .objetivoAprendizagem(this.objetivoAprendizagem)
                .dataCadastro(this.dataCadastro)
                .ativo(this.ativo)
                .build();
    }

    /**
     * Converte entidade Usuario para DTO.
     */
    public static UsuarioDTO fromEntity(Usuario usuario) {
        return UsuarioDTO.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .cpf(usuario.getCpf())
                .telefone(usuario.getTelefone())
                .areaInteresse(usuario.getAreaInteresse())
                .nivelExperiencia(usuario.getNivelExperiencia())
                .objetivoAprendizagem(usuario.getObjetivoAprendizagem())
                .dataCadastro(usuario.getDataCadastro())
                .ativo(usuario.getAtivo())
                .build();
    }
}
