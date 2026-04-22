package org.estudos.qa_automation_plataform.hooks;

import io.cucumber.java.After;
import org.estudos.qa_automation_plataform.core.context.ApiTestContext;
import org.estudos.qa_automation_plataform.core.database.PacienteDbVerifier;
import org.estudos.qa_automation_plataform.core.database.PixDbVerifier;
import org.estudos.qa_automation_plataform.domain.bancoDigital.dto.PixRequestDTO;
import org.estudos.qa_automation_plataform.domain.clinica.dto.PacienteRequestDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

public class DatabaseCleanupHooks {

    private static final Logger log = LoggerFactory.getLogger(DatabaseCleanupHooks.class);

    @Autowired
    private ApiTestContext context;

    @Autowired
    private PacienteDbVerifier dbVerifier;

    @Autowired
    private PixDbVerifier pixDbVerifier;
    /**
     * O atributo 'value' amarra este hook EXCLUSIVAMENTE a cenários com esta tag.
     * O atributo 'order = 1' garante a prioridade de execução caso existam múltiplos @After.
     */
    @After(value = "@cadastra-paciente", order = 1)
    public void limparMassaDeDadosDoPaciente() {
        log.info("Iniciando rotina de Teardown para @cadastra-paciente...");

        try {
            // Recuperamos o estado do contexto.
            // Usamos try-catch porque o teste pode ter falhado ANTES de setar o payload.
            PacienteRequestDTO payload = context.getPayloadAs(PacienteRequestDTO.class);

            if (payload != null && payload.cpf() != null) {
                log.info("Limpando paciente cirurgicamente no banco de Dev. CPF: {}", payload.cpf());

                // Dispara o DELETE no banco via JDBC
                dbVerifier.deletarPacienteFisicamentePorCpf(payload.cpf());

                log.info("Limpeza concluída com sucesso.");
            } else {
                log.warn("Payload não encontrado no contexto. Pulando limpeza de banco.");
            }
        } catch (Exception e) {
            // É fundamental capturar a exceção no Hook.
            // Se o Hook estourar um erro não tratado, ele mascara o erro original do teste no relatório do Allure.
            log.error("Falha crítica ao tentar limpar o banco de dados no Teardown. Intervenção manual pode ser necessária.", e);
        }
    }

    @After(value = "@cadastra-chave-pix", order = 1)
    public void limparMassaDeDadosChavePix() {
        log.info("Iniciando rotina de Teardown para @cadastra-chave-pix...");

        try {

            PixRequestDTO payload = context.getPayloadAs(PixRequestDTO.class);

            if (payload != null && payload.value() != null && payload.type() != null && payload.accountId() != null ) {
                log.info("Limpando a chave pix cirurgicamente no banco de Dev. AccountId: {}", payload.accountId());

                pixDbVerifier.deletarChavePix(payload.type(), payload.value(), payload.accountId());

                log.info("Limpeza concluída com sucesso.");
            } else {
                log.warn("Payload não encontrado no contexto. Pulando limpeza de banco.");
            }
        } catch (Exception e) {

            log.error("Falha crítica ao tentar limpar o banco de dados no Teardown. Intervenção manual pode ser necessária.", e);
        }
    }
}
