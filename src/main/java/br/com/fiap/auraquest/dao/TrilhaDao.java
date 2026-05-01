package br.com.fiap.auraquest.dao;

import br.com.fiap.auraquest.exception.EntidadeNaoEncontradaException;
import br.com.fiap.auraquest.model.Trilha;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class TrilhaDao {

    @Inject
    DataSource dataSource;



    public List<Trilha> listar() {
        List<Trilha> trilhas = new ArrayList<>();
        String sql = "SELECT ID_TRILHA, NM_TITULO, DS_DESCRICAO, DS_TIPO FROM T_TRILHA";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Trilha trilha = new Trilha(
                        rs.getLong("ID_TRILHA"),
                        rs.getString("NM_TITULO"),
                        rs.getString("DS_DESCRICAO"),
                        rs.getString("DS_TIPO")
                );
                trilhas.add(trilha);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar trilhas", e);
        }
        return trilhas;
    }

    public Trilha pesquisarPorId(long id) {
        String sql = "SELECT * FROM T_TRILHA WHERE ID_TRILHA = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Trilha(
                            rs.getLong("ID_TRILHA"),
                            rs.getString("NM_TITULO"),
                            rs.getString("DS_DESCRICAO"),
                            rs.getString("DS_TIPO")
                    );
                } else {
                    throw new EntidadeNaoEncontradaException("Trilha não encontrada com ID: " + id);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao pesquisar trilha", e);
        }
    }

    public List<Trilha> listarRecomendadasPorUsuario(long idUsuario) {
        List<Trilha> trilhas = new ArrayList<>();
        String sql =
                "(SELECT t.ID_TRILHA, t.NM_TITULO, t.DS_DESCRICAO, t.DS_TIPO " +
                        " FROM T_TRILHA t" +
                        " JOIN T_OPCAO o ON t.DS_SKILL_TAG = o.DS_SKILL_ASSOCIADA" +
                        " JOIN T_USUARIO_RESPOSTA ur ON ur.ID_OPCAO = o.ID_OPCAO" +
                        " WHERE ur.ID_USUARIO = ? AND t.DS_TIPO = 'Upskilling')" +
                        " UNION " +
                        "(SELECT t2.ID_TRILHA, t2.NM_TITULO, t2.DS_DESCRICAO, t2.DS_TIPO " +
                        " FROM T_TRILHA t2" +
                        " WHERE t2.DS_TIPO = 'Bem-Estar')";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Trilha trilha = new Trilha(
                            rs.getLong("ID_TRILHA"),
                            rs.getString("NM_TITULO"),
                            rs.getString("DS_DESCRICAO"),
                            rs.getString("DS_TIPO")
                    );
                    trilhas.add(trilha);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar trilhas recomendadas", e);
        }
        return trilhas;
    }
}