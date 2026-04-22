package org.estudos.qa_automation_plataform.domain.clinica.steps;

import org.estudos.qa_automation_plataform.core.context.ApiTestContext;
import org.estudos.qa_automation_plataform.core.database.PacienteDbVerifier;

import io.cucumber.java.en.Then;
import org.estudos.qa_automation_plataform.domain.clinica.dto.PacienteRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class ValidacaoBancoSteps {

    @Autowired
    private ApiTestContext context;

    @Autowired
    private PacienteDbVerifier dbVerifier; // Nosso JDBC Verifier da camada Core

    // ==========================================
    // ASSERT: Validação de Efeito Colateral (DB)
    // ==========================================
    @Then("garanto diretamente no banco que o paciente foi salvo com o email correto")
    public void garantoDiretamenteNoBancoQueOPacienteFoiSalvo() {
        // 1. Arrange interno: O que enviamos na API?
        PacienteRequestDTO payloadEnviado = context.getPayloadAs(PacienteRequestDTO.class);

        // 2. Act interno: Consultamos o banco de dados (Cloud/Dev) via JDBC
        String emailPersistido = dbVerifier.buscarEmailPorCpf(payloadEnviado.cpf())
                .orElseThrow(() -> new AssertionError(
                        "Falha Crítica E2E: A API retornou 201, mas o CPF " + payloadEnviado.cpf() + " não chegou ao banco de dados!"
                ));

        // 3. Assert: O dado no banco reflete o que foi enviado?
        assertThat(emailPersistido)
                .as("Integridade de dados: O email persistido deve ser exatamente o enviado na requisição")
                .isEqualTo(payloadEnviado.email());
    }
}
