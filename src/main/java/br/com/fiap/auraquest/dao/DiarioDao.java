package br.com.fiap.auraquest.dao;

import br.com.fiap.auraquest.exception.EntidadeNaoEncontradaException;
import br.com.fiap.auraquest.model.DiarioBemEstar;
import br.com.fiap.auraquest.model.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class DiarioDao {

    @Inject
    DataSource dataSource;

    @Inject
    UsuarioDao usuarioDao;

    public DiarioBemEstar cadastrar(DiarioBemEstar diario) {
        Usuario usuario = usuarioDao.pesquisarPorId(diario.getUsuario().getId());

        diario.setDataLog(LocalDate.now());

        String sql = "INSERT INTO T_DIARIO_BEM_ESTAR (ID_USUARIO, DT_LOG, NR_SENTIMENTO, DS_FEEDBACK) VALUES (?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[] { "ID_DIARIO" })) {

            ps.setLong(1, usuario.getId());
            ps.setDate(2, Date.valueOf(diario.getDataLog()));
            ps.setInt(3, diario.getSentimento());
            ps.setString(4, diario.getFeedback());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    diario.setId(rs.getLong(1));
                }
            }
            usuarioDao.adicionarXp(usuario.getId(), 5);

            diario.setUsuario(usuario);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar log do diário", e);
        }
        return diario;
    }

    public List<DiarioBemEstar> listarPorUsuario(long idUsuario) {
        List<DiarioBemEstar> diarios = new ArrayList<>();
        String sql = "SELECT " +
                "d.ID_DIARIO, d.DT_LOG, d.NR_SENTIMENTO, d.DS_FEEDBACK, " +
                "u.ID_USUARIO, u.NM_USUARIO, u.DS_EMAIL, u.NR_PONTOS_XP " +
                "FROM T_DIARIO_BEM_ESTAR d " +
                "JOIN T_USUARIO u ON d.ID_USUARIO = u.ID_USUARIO " +
                "WHERE d.ID_USUARIO = ? ORDER BY d.DT_LOG DESC";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    diarios.add(mapResultSetToDiario(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar diários do usuário", e);
        }
        return diarios;
    }

    public boolean usuarioJaPostouHoje(long idUsuario) {
        String sql = "SELECT 1 FROM T_DIARIO_BEM_ESTAR WHERE ID_USUARIO = ? AND TRUNC(DT_LOG) = TRUNC(SYSDATE)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar postagem", e);
        }
    }


    private DiarioBemEstar mapResultSetToDiario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario(
                rs.getLong("ID_USUARIO"),
                rs.getString("NM_USUARIO"),
                rs.getString("DS_EMAIL"),
                rs.getInt("NR_PONTOS_XP")
        );

        DiarioBemEstar diario = new DiarioBemEstar();
        diario.setId(rs.getLong("ID_DIARIO"));
        diario.setDataLog(rs.getDate("DT_LOG").toLocalDate());
        diario.setSentimento(rs.getInt("NR_SENTIMENTO"));
        diario.setFeedback(rs.getString("DS_FEEDBACK"));
        diario.setUsuario(usuario);

        return diario;
    }
}