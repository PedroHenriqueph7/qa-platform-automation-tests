package org.estudos.qa_automation_plataform.domain.bancoDigital.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.estudos.qa_automation_plataform.core.api.clients.PixApiClient;
import org.estudos.qa_automation_plataform.core.context.ApiTestContext;
import org.estudos.qa_automation_plataform.domain.bancoDigital.TypePix;
import org.estudos.qa_automation_plataform.domain.bancoDigital.dto.PixRequestDTO;

import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


public class CadastroPixKeySteps {

    private ApiTestContext testContext;
    private PixApiClient pixApiClient;

    public CadastroPixKeySteps(ApiTestContext testContext, PixApiClient pixApiClient) {
        this.testContext = testContext;
        this.pixApiClient = pixApiClient;
    }

    // Arrange
    @Given("que eu possuo as seguintes informações validas para cadastro")
    public void queEuPossuoAsSeguintesInformacoesValidasParaCadastro(DataTable dataTable) {
        Map<String, String> dadosCadastroPix = dataTable.asMaps().get(0);

        PixRequestDTO payload = new PixRequestDTO(
                Enum.valueOf(TypePix.class ,dadosCadastroPix.get("type")),
                dadosCadastroPix.get("value"),
                UUID.fromString(dadosCadastroPix.get("accountId"))
        );

        testContext.setPayload(payload);
    }

    // Act
    @When("eu faço a requisição POST de cadastro")
    public void euFacoARequisicaoPOSTDeCadastro() {

        PixRequestDTO payloadRecuperado = testContext.getPayloadAs(PixRequestDTO.class);

        testContext.setResponse(
                pixApiClient.getPixApiClient(payloadRecuperado)
        );
    }
    // Assert

    @Then("deve retornar o status code {int}")
    public void deveRetornarOStatusCode(int statusCode) {

        testContext.getResponse().then().statusCode(statusCode);
    }

    @And("a mensagem de retorno esperada {string}")
    public void aMensagemDeRetornoEsperada(String mensagemEsperada) {

        String corpoBrutoResposta = testContext.getResponse().asString();

        assertThat(corpoBrutoResposta)
                .as("O corpo da resposta (Raw String) deve conter a mensagem esperada")
                .contains(mensagemEsperada);

    }
}
