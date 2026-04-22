package org.estudos.qa_automation_plataform.core.context;

import io.cucumber.spring.CucumberContextConfiguration;
import org.estudos.qa_automation_plataform.QaPlatformConfig;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Esta classe é obrigatória. Ela avisa ao Cucumber:
 * "Antes de rodar os Steps, suba o contexto do Spring Boot usando a nossa configuração!"
 */
@CucumberContextConfiguration
@SpringBootTest(classes = QaPlatformConfig.class)
public class CucumberSpringConfiguration {
    // A classe fica vazia. As anotações fazem toda a mágica do Load-Time.
}
