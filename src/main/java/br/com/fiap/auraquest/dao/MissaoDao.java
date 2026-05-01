package br.com.fiap.auraquest.dao;

import br.com.fiap.auraquest.exception.EntidadeNaoEncontradaException;
import br.com.fiap.auraquest.model.Missao;
import br.com.fiap.auraquest.model.Trilha;
import br.com.fiap.auraquest.model.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class MissaoDao {

    @Inject
    DataSource dataSource;


    @Inject
    UsuarioDao usuarioDao;
    @Inject
    TrilhaDao trilhaDao;

    public Missao cadastrar(Missao missao) {
        Usuario usuario = usuarioDao.pesquisarPorId(missao.getUsuario().getId());
        Trilha trilha = trilhaDao.pesquisarPorId(missao.getTrilha().getId());

        String sql = "INSERT INTO T_MISSAO (ID_USUARIO, ID_TRILHA, NR_PROGRESSO, DS_STATUS, DT_INICIO) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[] { "ID_MISSAO" })) {

            ps.setLong(1, usuario.getId());
            ps.setLong(2, trilha.getId());
            ps.setInt(3, 0);
            ps.setString(4, "EM_PROGRESSO");
            ps.setDate(5, Date.valueOf(java.time.LocalDate.now()));

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    missao.setId(rs.getLong(1));
                }
            }

            missao.setUsuario(usuario);
            missao.setTrilha(trilha);
            missao.setProgresso(0);
            missao.setStatus("EM_PROGRESSO");
            missao.setDataInicio(java.time.LocalDate.now());

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao iniciar missão", e);
        }
        return missao;
    }

    public List<Missao> listarPorUsuario(long idUsuario) {
        List<Missao> missoes = new ArrayList<>();
        String sql = "SELECT " +
                "m.ID_MISSAO, m.NR_PROGRESSO, m.DS_STATUS, m.DT_INICIO, m.DT_CONCLUSAO, " +
                "u.ID_USUARIO, u.NM_USUARIO, u.DS_EMAIL, u.NR_PONTOS_XP, " +
                "t.ID_TRILHA, t.NM_TITULO, t.DS_DESCRICAO, t.DS_TIPO " +
                "FROM T_MISSAO m " +
                "JOIN T_USUARIO u ON m.ID_USUARIO = u.ID_USUARIO " +
                "JOIN T_TRILHA t ON m.ID_TRILHA = t.ID_TRILHA " +
                "WHERE m.ID_USUARIO = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    missoes.add(mapResultSetToMissao(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar missões do usuário", e);
        }
        return missoes;
    }

    private Missao mapResultSetToMissao(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario(
                rs.getLong("ID_USUARIO"),
                rs.getString("NM_USUARIO"),
                rs.getString("DS_EMAIL"),
                rs.getInt("NR_PONTOS_XP")
        );

        Trilha trilha = new Trilha(
                rs.getLong("ID_TRILHA"),
                rs.getString("NM_TITULO"),
                rs.getString("DS_DESCRICAO"),
                rs.getString("DS_TIPO")
        );

        Missao missao = new Missao();
        missao.setId(rs.getLong("ID_MISSAO"));
        missao.setProgresso(rs.getInt("NR_PROGRESSO"));
        missao.setStatus(rs.getString("DS_STATUS"));
        missao.setDataInicio(rs.getDate("DT_INICIO").toLocalDate());

        Date dataConclusao = rs.getDate("DT_CONCLUSAO");
        if (dataConclusao != null) {
            missao.setDataConclusao(dataConclusao.toLocalDate());
        }

        missao.setUsuario(usuario);
        missao.setTrilha(trilha);

        return missao;
    }



    public Missao atualizarProgresso(long idMissao, int novoProgresso) {
        Missao missao = pesquisarPorIdSimples(idMissao); // Criaremos este método abaixo

        String novoStatus = (novoProgresso >= 100) ? "COMPLETA" : "EM_PROGRESSO";
        LocalDate dataConclusao = (novoProgresso >= 100) ? LocalDate.now() : null;

        String sql = "UPDATE T_MISSAO SET NR_PROGRESSO = ?, DS_STATUS = ?, DT_CONCLUSAO = ? WHERE ID_MISSAO = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, novoProgresso);
            ps.setString(2, novoStatus);
            ps.setDate(3, (dataConclusao != null) ? Date.valueOf(dataConclusao) : null);
            ps.setLong(4, idMissao);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new EntidadeNaoEncontradaException("Missão não encontrada para atualizar progresso: " + idMissao);
            }

            // Se a missão foi completada AGORA (e não antes)
            if ("COMPLETA".equals(novoStatus) && !"COMPLETA".equals(missao.getStatus())) {
                usuarioDao.adicionarXp(missao.getUsuario().getId(), 100);
            }

            // Retorna o objeto atualizado
            missao.setProgresso(novoProgresso);
            missao.setStatus(novoStatus);
            missao.setDataConclusao(dataConclusao);
            return missao;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar progresso da missão", e);
        }
    }

    public Missao pesquisarPorIdSimples(long idMissao) {
        String sql = "SELECT ID_MISSAO, ID_USUARIO, DS_STATUS FROM T_MISSAO WHERE ID_MISSAO = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idMissao);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Missao missao = new Missao();
                    missao.setId(rs.getLong("ID_MISSAO"));
                    missao.setStatus(rs.getString("DS_STATUS"));

                    Usuario uStub = new Usuario();
                    uStub.setId(rs.getLong("ID_USUARIO"));
                    missao.setUsuario(uStub); // Define o stub do usuário

                    return missao;
                } else {
                    throw new EntidadeNaoEncontradaException("Missão não encontrada: " + idMissao);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao pesquisar missão", e);
        }
    }
}