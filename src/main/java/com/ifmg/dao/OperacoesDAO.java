package com.ifmg.dao;

import com.ifmg.model.Usuario;
import com.ifmg.relatorios.RelatorioArrecadacaoDoador;
import com.ifmg.relatorios.RelatorioDuracaoProjeto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// --- DAO (Data Access Object) ---
public class OperacoesDAO {

    // --- MÉTODOS CRUD PARA USUARIO ---

    public Usuario createUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (login, senha, email) VALUES (?, ?, ?)";
        try (Connection conn = com.ifmg.dao.DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, usuario.getLogin());
            pstmt.setString(2, "senha_hash_exemplo"); // Em um sistema real, a senha seria hasheada
            pstmt.setString(3, usuario.getEmail());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) usuario.setId(rs.getLong(1));
            }
            return usuario;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir usuário: " + e.getMessage());
            return null;
        }
    }

    public void updateUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET email = ? WHERE id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, usuario.getEmail());
            pstmt.setLong(2, usuario.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar usuário: " + e.getMessage());
        }
    }

    public void deleteUsuario(long id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao deletar usuário: " + e.getMessage());
        }
    }

    public List<Usuario> listarTodosUsuarios() {
        String sql = "SELECT * FROM usuarios ORDER BY id";
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection conn = com.ifmg.dao.DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getLong("id"));
                u.setLogin(rs.getString("login"));
                u.setEmail(rs.getString("email"));
                usuarios.add(u);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar usuários: " + e.getMessage());
        }
        return usuarios;
    }

    // --- MÉTODOS DE RELATÓRIO ---

    public List<RelatorioArrecadacaoDoador> totalArrecadadoPorDoadorNoMes(int ano, int mes) {
        String sql = "SELECT c.nome, SUM(d.quantidade) as soma " +
                "FROM contribuintes c JOIN doacoes d ON c.id = d.contribuinte_id " +
                "WHERE d.tipo = 'DINHEIRO' AND YEAR(d.data) = ? AND MONTH(d.data) = ? " +
                "GROUP BY c.nome ORDER BY soma DESC";
        List<com.ifmg.relatorios.RelatorioArrecadacaoDoador> relatorio = new ArrayList<>();
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ano);
            pstmt.setInt(2, mes);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                relatorio.add(new RelatorioArrecadacaoDoador(rs.getString("nome"), rs.getDouble("soma")));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao gerar relatório de arrecadação: " + e.getMessage());
        }
        return relatorio;
    }

    public List<com.ifmg.relatorios.RelatorioDuracaoProjeto> duracaoProjetosFinalizados() {
        String sql = "SELECT nome, data_inicial, data_final, " +
                "DATEDIFF(data_final, data_inicial) AS duracao_em_dias, " +
                "TIMESTAMPDIFF(MONTH, data_inicial, data_final) AS meses_completos " +
                "FROM projetos WHERE data_final IS NOT NULL AND data_final < CURDATE() " +
                "ORDER BY duracao_em_dias DESC";
        List<RelatorioDuracaoProjeto> relatorio = new ArrayList<>();
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                relatorio.add(new RelatorioDuracaoProjeto(
                        rs.getString("nome"),
                        rs.getInt("duracao_em_dias"),
                        rs.getInt("meses_completos")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao gerar relatório de duração de projetos: " + e.getMessage());
        }
        return relatorio;
    }
}
