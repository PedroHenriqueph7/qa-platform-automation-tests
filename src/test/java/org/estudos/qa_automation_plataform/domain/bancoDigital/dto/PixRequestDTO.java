package org.estudos.qa_automation_plataform.domain.bancoDigital.dto;

import org.estudos.qa_automation_plataform.domain.bancoDigital.TypePix;

import java.util.UUID;

public record PixRequestDTO(
        TypePix type,
        String value,
        UUID accountId
) {


}
