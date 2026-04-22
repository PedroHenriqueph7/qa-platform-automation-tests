package org.estudos.qa_automation_plataform;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

/**
 * Ponto de partida do contexto do Spring para a plataforma de testes.
 * Substitui a necessidade de uma @SpringBootApplication em src/main/java.
 */
@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan(basePackages = "org.estudos.qa_automation_plataform")
public class QaPlatformConfig {
}
