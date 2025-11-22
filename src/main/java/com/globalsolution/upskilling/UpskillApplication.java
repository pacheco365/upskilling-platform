package com.globalsolution.upskilling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Upskilling Platform.
 *
 * Plataforma de Upskilling/Reskilling para o Futuro do Trabalho
 * Global Solution 2025 - FIAP
 *
 * Tema: O Futuro do Trabalho
 * ODS relacionados:
 * - ODS 4: Educação de Qualidade
 * - ODS 8: Trabalho Decente e Crescimento Econômico
 * - ODS 9: Indústria, Inovação e Infraestrutura
 * - ODS 10: Redução das Desigualdades
 *
 * A plataforma permite que profissionais se qualifiquem e requalifiquem
 * para as demandas do mercado de trabalho de 2030+, com foco em
 * competências tecnológicas e humanas do futuro.
 */
@SpringBootApplication
public class UpskillApplication {

    public static void main(String[] args) {
        SpringApplication.run(UpskillApplication.class, args);
        System.out.println("========================================");
        System.out.println("  UPSKILLING PLATFORM - INICIADA");
        System.out.println("  Global Solution 2025");
        System.out.println("  O Futuro do Trabalho");
        System.out.println("========================================");
        System.out.println("  API: http://localhost:8080");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("========================================");
    }
}
