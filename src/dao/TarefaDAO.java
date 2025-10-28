package dao;

import model.Tarefa;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO {

    // ------------------------------------
    // READ - Buscar todas as tarefas
    // ------------------------------------
    public List<Tarefa> buscarTodos() {
        List<Tarefa> tarefas = new ArrayList<>();
        String sql = "SELECT * FROM tarefas";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Tarefa tarefa = new Tarefa(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        rs.getBoolean("concluida")
                );
                tarefas.add(tarefa);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar tarefas: " + e.getMessage());
            e.printStackTrace();
        }
        return tarefas;
    }

    // ------------------------------------
    // READ BY ID - Buscar tarefa por ID
    // ------------------------------------
    public Tarefa buscarPorId(Long id) {
        Tarefa tarefa = null;
        String sql = "SELECT id, nome, descricao, concluida FROM tarefas WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    tarefa = new Tarefa(
                            rs.getLong("id"),
                            rs.getString("nome"),
                            rs.getString("descricao"),
                            rs.getBoolean("concluida")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar tarefa por ID: " + id + ". Detalhes: " + e.getMessage());
            e.printStackTrace();
        }
        return tarefa;
    }

    // ------------------------------------
    // CREATE - Inserir nova tarefa
    // ------------------------------------
    public void inserir(Tarefa tarefa) {
        String sql = "INSERT INTO tarefas (nome, descricao, concluida) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, tarefa.getNome());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.getConcluida());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    tarefa.setId(rs.getLong(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir tarefa: " + tarefa.getDescricao() + ". Detalhes: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ------------------------------------
    // UPDATE - Atualizar tarefa existente
    // ------------------------------------
    public void atualizar(Tarefa tarefa) {
        String sql = "UPDATE tarefas SET nome = ?, descricao = ?, concluida = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tarefa.getNome());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.getConcluida());
            stmt.setLong(4, tarefa.getId());

            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Tarefa ID " + tarefa.getId() + " atualizada. Linhas afetadas: " + linhasAfetadas);

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar tarefa ID: " + tarefa.getId() + ". Detalhes: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ------------------------------------
    // DELETE - Excluir tarefa por ID
    // ------------------------------------
    public void deletar(Long id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Tentativa de deletar tarefa ID " + id + ". Linhas afetadas: " + linhasAfetadas);

        } catch (SQLException e) {
            System.err.println("Erro ao deletar tarefa ID: " + id + ". Detalhes: " + e.getMessage());
            e.printStackTrace();
        }
    }
}