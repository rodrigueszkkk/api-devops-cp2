package br.com.fiap.auraquest.dao;

import br.com.fiap.auraquest.model.Opcao;
import br.com.fiap.auraquest.model.Pergunta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class QuestionarioDao {

    @Inject
    DataSource dataSource;

    // Método principal para carregar o questionário no ecrã
    public List<Pergunta> listarPerguntasComOpcoes() {
        List<Pergunta> perguntas = new ArrayList<>();
        String sqlPerguntas = "SELECT ID_PERGUNTA, DS_TEXTO, DS_TIPO_SELECAO FROM T_PERGUNTA";
        String sqlOpcoes = "SELECT ID_OPCAO, DS_TEXTO_OPCAO, DS_SKILL_ASSOCIADA FROM T_OPCAO WHERE ID_PERGUNTA = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement psPerguntas = conn.prepareStatement(sqlPerguntas);
             ResultSet rsPerguntas = psPerguntas.executeQuery()) {

            while (rsPerguntas.next()) {
                Pergunta p = new Pergunta();
                p.setId(rsPerguntas.getLong("ID_PERGUNTA"));
                p.setTexto(rsPerguntas.getString("DS_TEXTO"));
                p.setTipoSelecao(rsPerguntas.getString("DS_TIPO_SELECAO"));

                List<Opcao> opcoes = new ArrayList<>();
                try (PreparedStatement psOpcoes = conn.prepareStatement(sqlOpcoes)) {
                    psOpcoes.setLong(1, p.getId());
                    try (ResultSet rsOpcoes = psOpcoes.executeQuery()) {
                        while (rsOpcoes.next()) {
                            Opcao o = new Opcao();
                            o.setId(rsOpcoes.getLong("ID_OPCAO"));
                            o.setTextoOpcao(rsOpcoes.getString("DS_TEXTO_OPCAO"));
                            o.setSkillAssociada(rsOpcoes.getString("DS_SKILL_ASSOCIADA"));
                            opcoes.add(o);
                        }
                    }
                }
                p.setOpcoes(opcoes);
                perguntas.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar perguntas e opções", e);
        }
        return perguntas;
    }

    // Método para salvar as respostas do utilizador
    public void salvarRespostas(long idUsuario, List<Long> idsOpcoes) {
        String sqlDelete = "DELETE FROM T_USUARIO_RESPOSTA WHERE ID_USUARIO = ?";

        String sqlInsert = "INSERT INTO T_USUARIO_RESPOSTA (ID_USUARIO, ID_OPCAO, DT_RESPOSTA) VALUES (?, ?, SYSDATE)";

        try (Connection conn = dataSource.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psDelete = conn.prepareStatement(sqlDelete)) {
                psDelete.setLong(1, idUsuario);
                psDelete.executeUpdate();
            }

            try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                for (Long idOpcao : idsOpcoes) {
                    psInsert.setLong(1, idUsuario);
                    psInsert.setLong(2, idOpcao);
                    psInsert.addBatch();
                }
                psInsert.executeBatch();
            }

            conn.commit();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar respostas do questionário", e);
        }
    }
}