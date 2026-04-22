package org.estudos.qa_automation_plataform.domain.clinica.dto;

public record PacienteResponseDTO(
        String id,
        String nome,
        String cpf,
        String status
) {}
