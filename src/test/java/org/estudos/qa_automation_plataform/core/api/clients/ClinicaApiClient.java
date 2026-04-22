package org.estudos.qa_automation_plataform.core.api.clients;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.estudos.qa_automation_plataform.core.api.RestAssuredConfigManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ClinicaApiClient {

    @Autowired
    private RestAssuredConfigManager configManager;

    private static final String PACIENTES_ENDPOINT = "/api/v1/pacientes";

    public Response cadastrarPaciente(Object payload) {
        return RestAssured.given()
                .spec(configManager.getClinicaApiSpec())
                .body(payload)
                .when()
                .post(PACIENTES_ENDPOINT);
    }

    public Response buscarPacientePorCpf(String cpf) {
        return RestAssured.given()
                .spec(configManager.getClinicaApiSpec())
                .pathParam("cpf", cpf)
                .when()
                .get(PACIENTES_ENDPOINT + "/cpf/{cpf}");
    }
}
