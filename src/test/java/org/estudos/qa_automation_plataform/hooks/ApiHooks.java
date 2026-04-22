package org.estudos.qa_automation_plataform.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class ApiHooks {

    private static final Logger log = LoggerFactory.getLogger(ApiHooks.class);

    /**
     * Executa antes de TODOS os cenários, independente de tags.
     */
    @Before(order = 1)
    public void setupInicial(Scenario scenario) {
        String correlationId = UUID.randomUUID().toString();

        log.info("==========================================================================");
        log.info("Iniciando Cenário: {}", scenario.getName());
        log.info("Correlation ID: {}", correlationId);
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("==========================================================================");

        // Se futuramente você quiser injetar esse Correlation ID no RestAssured,
        // você pode guardar essa variável no ApiTestContext aqui.
    }
}
