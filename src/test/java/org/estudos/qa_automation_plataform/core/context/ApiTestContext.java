package org.estudos.qa_automation_plataform.core.context;

import io.cucumber.spring.ScenarioScope;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.springframework.stereotype.Component;

@Component
@ScenarioScope
public class ApiTestContext {

    private Object payload;
    private RequestSpecification requestSpec;
    private Response response;

    public void setPayload(Object payload) { this.payload = payload; }

    // O "Pulo do Gato": Cast seguro usando Generics para evitar Code Smells nos Steps
    @SuppressWarnings("unchecked")
    public <T> T getPayloadAs(Class<T> clazz) {
        return (T) this.payload;
    }

    public RequestSpecification getRequestSpec() { return requestSpec; }
    public void setRequestSpec(RequestSpecification requestSpec) { this.requestSpec = requestSpec; }

    public Response getResponse() { return response; }
    public void setResponse(Response response) { this.response = response; }
}
