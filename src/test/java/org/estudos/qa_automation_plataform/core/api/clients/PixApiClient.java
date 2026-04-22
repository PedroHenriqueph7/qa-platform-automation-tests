package org.estudos.qa_automation_plataform.core.api.clients;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.estudos.qa_automation_plataform.config.TargetEnvConfig;
import org.estudos.qa_automation_plataform.core.api.RestAssuredConfigManager;
import org.springframework.stereotype.Component;

@Component
public class PixApiClient {

    private final RestAssuredConfigManager configManager;

    public PixApiClient(RestAssuredConfigManager configManager) {
        this.configManager = configManager;
    }

    public Response getPixApiClient(Object payload) {
        return RestAssured.given()
                .spec(configManager.getPixApiSpec())
                .body(payload)
                .when()
                .post("pixkeys/cadastrar-pix");
    }
}
