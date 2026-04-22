package org.estudos.qa_automation_plataform.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Mapeamento Cloud-Native das variáveis de ambiente e URIs do YAML.
 * Garante Type-Safety e Fail-Fast durante a inicialização da suíte de testes.
 */
@Configuration
@ConfigurationProperties(prefix = "services")
public class TargetEnvConfig {

    // O nome da variável em CamelCase (clinicaApi) mapeia automaticamente
    // para o Kebab-Case do YAML (clinica-api)
    private ApiConfig clinicaApi;
    private ApiConfig pixApi;
    // Preparado para expansão futura (ex: private ApiConfig pagamentoApi;)

    public ApiConfig getClinicaApi() {
        return clinicaApi;
    }

    public ApiConfig getPixApi() {return pixApi; }
    // Getters e Setters são estritamente OBRIGATÓRIOS para o Spring Boot conseguir
    // injetar os valores refletidos do application.yml
    public void setClinicaApi(ApiConfig clinicaApi) {
        this.clinicaApi = clinicaApi;
    }

    public void setPixApi(ApiConfig pixApi) {
        this.pixApi = pixApi;
    }

    /**
     * Classe interna estática para representar os atributos de cada API.
     */
    public static class ApiConfig {
        private String baseUri;

        public String getBaseUri() {
            return baseUri;
        }

        public void setBaseUri(String baseUri) {
            this.baseUri = baseUri;
        }
    }
}
