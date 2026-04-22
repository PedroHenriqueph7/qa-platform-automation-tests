package org.estudos.qa_automation_plataform.domain.clinica.dto;

public record PacienteRequestDTO(
        String nome,
        String cpf,
        String email
) {}
