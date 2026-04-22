package org.estudos.qa_automation_plataform.core.database;

import org.estudos.qa_automation_plataform.domain.bancoDigital.TypePix;
import org.estudos.qa_automation_plataform.domain.bancoDigital.dto.PixResponseDTO;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class PixDbVerifier {

    private final JdbcTemplate jdbcTemplate;

    public PixDbVerifier(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<PixResponseDTO> buscarPixKeyValue(String value) {
        String consultaSQL = "SELECT type, value, account_id FROM tb_pix_key WHERE value = ?";

        try {
            // Utilizamos uma função Lambda (RowMapper) para mapear o ResultSet para o DTO
            PixResponseDTO pixEncontrado = jdbcTemplate.queryForObject(
                    consultaSQL,
                    (rs, rowNum) -> new PixResponseDTO(
                            TypePix.valueOf(rs.getString("type")),
                            rs.getString("value"),
                            rs.getObject("account_id", UUID.class) // Fazemos o 'de-para' exato
                    ),
                    value
            );

            return Optional.ofNullable(pixEncontrado);

        } catch (EmptyResultDataAccessException e) {
            // Esta exceção específica é lançada pelo Spring quando a query retorna 0 linhas
            return Optional.empty();
        }
    }

    public void deletarChavePix(TypePix type, String value, UUID accountId) {

        String consultaSQL = "DELETE FROM tb_pix_key WHERE type = ? AND value = ? AND account_id = ?";

        jdbcTemplate.update(consultaSQL, type.toString(), value, accountId);
    }
}
