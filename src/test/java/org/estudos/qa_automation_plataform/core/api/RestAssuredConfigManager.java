package org.estudos.qa_automation_plataform.core.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.estudos.qa_automation_plataform.config.TargetEnvConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.test.web.client.RequestExpectationManager;

@Component
public class RestAssuredConfigManager {

    @Autowired
    private TargetEnvConfig envConfig;

    /**
     * Retorna a especificação base para a API da Clínica.
     * Pronta para receber injeção de tokens JWT no futuro se necessário.
     */
    public RequestSpecification getClinicaApiSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(envConfig.getClinicaApi().getBaseUri())
                .setContentType(ContentType.JSON)
                .addHeader("X-Automation-Test", "true")// Header útil para trace no Datadog/Kibana
                .build();
    }

    public RequestSpecification getPixApiSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(envConfig.getPixApi().getBaseUri())
                .setContentType(ContentType.JSON)
                .build();
    }
}
