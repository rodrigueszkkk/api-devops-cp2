package br.com.fiap.auraquest.dao;

import br.com.fiap.auraquest.exception.EntidadeNaoEncontradaException;
import br.com.fiap.auraquest.model.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class UsuarioDao {

    @Inject
    DataSource dataSource;

    public Usuario cadastrar(Usuario usuario) {
        String sql = "INSERT INTO T_USUARIO (NM_USUARIO, DS_EMAIL, NR_PONTOS_XP) VALUES (?, ?, 0)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[] { "ID_USUARIO" })) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    usuario.setId(rs.getLong(1));
                    usuario.setPontosXp(0);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException("Erro ao cadastrar usuário", e);
        }
        return usuario;
    }

    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT ID_USUARIO, NM_USUARIO, DS_EMAIL, NR_PONTOS_XP FROM T_USUARIO";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                usuarios.add(mapResultSetToUsuario(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar usuários", e);
        }
        return usuarios;
    }

    public Usuario pesquisarPorId(long id) {
        String sql = "SELECT * FROM T_USUARIO WHERE ID_USUARIO = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                } else {
                    throw new EntidadeNaoEncontradaException("Usuário não encontrado com ID: " + id);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao pesquisar usuário", e);
        }
    }


    public Usuario pesquisarPorEmail(String email) {
        String sql = "SELECT * FROM T_USUARIO WHERE DS_EMAIL = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                } else {
                    throw new EntidadeNaoEncontradaException("Usuário não encontrado com o e-mail: " + email);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao pesquisar por e-mail", e);
        }
    }


    public Usuario atualizar(Usuario usuario) {
        String sql = "UPDATE T_USUARIO SET NM_USUARIO = ?, DS_EMAIL = ?, NR_PONTOS_XP = ? WHERE ID_USUARIO = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setInt(3, usuario.getPontosXp());
            ps.setLong(4, usuario.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new EntidadeNaoEncontradaException("Usuário não encontrado para atualização com ID: " + usuario.getId());
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar usuário", e);
        }
        return usuario;
    }

    public void remover(long id) {
        String sql = "DELETE FROM T_USUARIO WHERE ID_USUARIO = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new EntidadeNaoEncontradaException("Usuário não encontrado para remoção com ID: " + id);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover usuário", e);
        }
    }

    private Usuario mapResultSetToUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getLong("ID_USUARIO"),
                rs.getString("NM_USUARIO"),
                rs.getString("DS_EMAIL"),
                rs.getInt("NR_PONTOS_XP")
        );
    }

    public void adicionarXp(long idUsuario, int pontosGanhos) {
        String sql = "UPDATE T_USUARIO SET NR_PONTOS_XP = NR_PONTOS_XP + ? WHERE ID_USUARIO = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pontosGanhos);
            ps.setLong(2, idUsuario);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new EntidadeNaoEncontradaException("Usuário não encontrado para adicionar XP: " + idUsuario);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar XP ao usuário", e);
        }
    }
}