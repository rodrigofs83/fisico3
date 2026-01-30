/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fisico.fisico3.dao;

import com.fisico.fisico3.interfaces.GenericRepository;
import com.fisico.fisico3.model.User;
import com.fisico.fisico3.sqlite.ConexaoSQLiteJDBC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author POSITIVO
 */
public class UserDao implements GenericRepository<User> {
    public UserDao(){}

    @Override
    public Boolean create(User user) throws SQLException {
        String sql = "INSERT INTO tb_User(NOME,SENHA) VALUES(?,?)";
        boolean rst = false;
        if (user.getId() != null) {
            // Se o aluno já tiver um ID, atualiza-o
            System.out.println("metodo put");
            rst = update(user);
            return rst;
        } else {
            System.out.println(user.getId());

            try (Connection conn = ConexaoSQLiteJDBC.getConexao()) {
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, user.getNome());
                    stmt.setString(2, user.getSenha());
                    stmt.executeUpdate();
                    System.out.println("user inseria sucesso.");
                    rst = true;
                }
            } catch (SQLException e) {
                System.err.println("Erro ao adiciona user ." + e);
                rst = false;
            }

            return rst;
        }
    }

    

    @Override
    public Boolean update(User user) throws SQLException {
        String sql = "UPDATE tb_User SET  NOME = ?, SENHA = ? WHERE id = ?";
        Optional<User> user_bd = this.find(user.getId());
        user_bd.get().setNome(user.getNome());
        user_bd.get().setSenha(user.getSenha());
        try (Connection conn = ConexaoSQLiteJDBC.getConexao()) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, user.getNome());
                stmt.setString(2, user.getSenha());
                stmt.setInt(3, user.getId());

                int rowsUpdated = stmt.executeUpdate();
                return rowsUpdated > 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar modalidade: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean delete(User user) throws SQLException {
         String sql = "DELETE FROM tb_User WHERE ID = ?";

        try (Connection conn = ConexaoSQLiteJDBC.getConexao()) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, user.getId());

                stmt.executeUpdate();

                System.out.println("usuario excluído com sucesso.");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir o ,usuario.");
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List getAll() throws SQLException {
         List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM tb_User";
        try (Connection conn = ConexaoSQLiteJDBC.getConexao()) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                try (ResultSet rs = stmt.executeQuery()) {

                    while (rs.next()) {
                        int id = rs.getInt("ID");
                        String nome = rs.getString("NOME");
                        String senha = rs.getString("SENHA");

                        User user = new User(id, nome, senha);
                        users.add(user);
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao obter todos usuarios.");
            e.printStackTrace();
        }
        return users;
    }

    @Override
    public Optional find(Integer id) throws SQLException {
          Optional<User> user = Optional.empty();
        try (Connection conn = ConexaoSQLiteJDBC.getConexao()) {
            String sql = "SELECT * FROM tb_User WHERE ID = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        User newUser = new User();
                        newUser.setId(rs.getInt("id"));
                        newUser.setNome(rs.getString("nome"));
                        newUser.setSenha(rs.getString("senha"));
                        user = Optional.of(newUser);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter usuario pelo ID.");
            e.printStackTrace();
        }
        return user;
    }
    
}
