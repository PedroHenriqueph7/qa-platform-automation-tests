package org.estudos.qa_automation_plataform.domain.bancoDigital.steps;

import io.cucumber.java.en.And;
import org.estudos.qa_automation_plataform.core.context.ApiTestContext;
import org.estudos.qa_automation_plataform.core.database.PixDbVerifier;
import org.estudos.qa_automation_plataform.domain.bancoDigital.dto.PixRequestDTO;
import org.estudos.qa_automation_plataform.domain.bancoDigital.dto.PixResponseDTO;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


public class ValidacaoBancoPixKeySteps {

    private PixDbVerifier pixDbVerifier;
    private ApiTestContext testContext;

    public ValidacaoBancoPixKeySteps(PixDbVerifier pixDbVerifier, ApiTestContext apiTestContext) {
        this.pixDbVerifier = pixDbVerifier;
        this.testContext = apiTestContext;
    }

    @And("os dados devem ser pesistidos no banco de dados")
    public void osDadosDevemSerPesistidosNoBancoDeDados() {

        PixRequestDTO payloadEnviado = testContext.getPayloadAs(PixRequestDTO.class);

        String valueEnviado = payloadEnviado.value();

        PixResponseDTO pixKeySalvoBanco = pixDbVerifier.buscarPixKeyValue(valueEnviado).orElseThrow(() -> new RuntimeException("Chave pix cadastrada não encontrada foi encontrada no banco"));

        assertThat(pixKeySalvoBanco)
                .usingRecursiveComparison()
                .isEqualTo(payloadEnviado);
    }
}
