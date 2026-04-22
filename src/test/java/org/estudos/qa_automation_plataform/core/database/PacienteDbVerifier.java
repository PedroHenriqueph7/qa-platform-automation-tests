package org.estudos.qa_automation_plataform.core.database;

import org.estudos.qa_automation_plataform.domain.bancoDigital.TypePix;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.UUID;

@Component
public class PacienteDbVerifier {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public PacienteDbVerifier(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<String> buscarEmailPorCpf(String cpf) {
        String sql = "SELECT email FROM pacientes WHERE cpf = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql, String.class, cpf));
        } catch (Exception e) {
            return Optional.empty(); // Retorna vazio se não encontrar, evitando quebrar o framework
        }
    }

    public void deletarPacienteFisicamentePorCpf(String cpf) {
        String sql = "DELETE FROM pacientes WHERE cpf = ?";
        jdbcTemplate.update(sql, cpf);
    }
}
