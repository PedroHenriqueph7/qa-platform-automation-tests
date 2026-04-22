package org.estudos.qa_automation_plataform.domain.clinica.steps;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.estudos.qa_automation_plataform.core.api.clients.ClinicaApiClient;
import org.estudos.qa_automation_plataform.core.context.ApiTestContext;
import org.estudos.qa_automation_plataform.domain.clinica.dto.PacienteRequestDTO;
import org.hamcrest.Matchers;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class CadastroPacienteSteps {

    @Autowired
    private ApiTestContext context; // Nosso state manager (Thread-Safe)

    @Autowired
    private ClinicaApiClient clinicaClient; // Nosso Service Object (Black-Box)

    // ==========================================
    // ARRANGE: Preparação dos Dados
    // ==========================================
    @Given("que possuo dados válidos de um paciente chamado {string} com CPF {string}")
    public void quePossuoDadosValidosDeUmPaciente(String nome, String cpf) {
        // Criamos o DTO tipado. (O e-mail e telefone poderiam ser gerados via Faker, mas mantemos fixo para o exemplo)
        PacienteRequestDTO payload = new PacienteRequestDTO(nome, cpf, "pedro.silva@qa.com");

        // Salvamos no contexto para uso nos próximos steps
        context.setPayload(payload);
    }

    // ==========================================
    // ACT: Ação contra o Sistema
    // ==========================================
    @When("eu enviar a requisição de cadastro para a API de pacientes")
    public void euEnviarARequisicaoDeCadastro() {
        // Recuperamos o payload do Arrange
        PacienteRequestDTO payload = context.getPayloadAs(PacienteRequestDTO.class);

        // Delegamos a chamada HTTP para o Client da camada Core e guardamos a resposta
        context.setResponse(clinicaClient.cadastrarPaciente(payload));
    }

    // ==========================================
    // ASSERT: Validação de Contrato HTTP
    // ==========================================
    @Then("o status code da resposta deve ser {int}")
    public void oStatusCodeDaRespostaDeveSer(int statusCodeEsperado) {
        // Validação estrita do contrato da API (RestAssured faz isso de forma elegante)
        context.getResponse().then().statusCode(statusCodeEsperado);
    }

    @And("deve retorna os dados cadastrado do paciente")
    public void deveRetornaOsDadosDoPacienteCadastrados() {

        PacienteRequestDTO payload = context.getPayloadAs(PacienteRequestDTO.class);

        context.getResponse().then().body("nome", Matchers.equalTo(payload.nome()));
        context.getResponse().then().body("cpf", Matchers.equalTo(payload.cpf()));
        context.getResponse().then().body("email", Matchers.equalTo(payload.email()));

    }
}
