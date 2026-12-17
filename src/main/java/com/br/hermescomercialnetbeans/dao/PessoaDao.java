package com.br.hermescomercialnetbeans.dao;

import com.br.hermescomercialnetbeans.connectionDB.PostgreSQLConnection;
import com.br.hermescomercialnetbeans.model.Pessoa;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaDao {
    
    private static final Logger logger = LogManager.getLogger(PessoaDao.class);
    
    public PessoaDao() {
    }
    
    public void salvar(Pessoa pessoa) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "INSERT INTO pessoas (nome, tipo_pessoa, telefone, email, cpf, cnpj, endereco, bairro, cidade, estado, cep) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getTipoPessoa());
            stmt.setString(3, pessoa.getTelefone());
            stmt.setString(4, pessoa.getEmail());
            stmt.setString(5, pessoa.getCpf());
            stmt.setString(6, pessoa.getCnpj());
            stmt.setString(7, pessoa.getEndereco());
            stmt.setString(8, pessoa.getBairro());
            stmt.setString(9, pessoa.getCidade());
            stmt.setString(10, pessoa.getEstado());
            stmt.setString(11, pessoa.getCep());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                pessoa.setId(rs.getInt(1));
            }
            
            logger.info("Pessoa salva com sucesso: " + pessoa.getNome());
        } catch (SQLException e) {
            logger.error("Erro ao salvar pessoa: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }
    
    public void update(Pessoa pessoa) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "UPDATE pessoas SET nome = ?, tipo_pessoa = ?, telefone = ?, email = ?, cpf = ?, cnpj = ?, endereco = ?, bairro = ?, cidade = ?, estado = ?, cep = ? WHERE id = ?";
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getTipoPessoa());
            stmt.setString(3, pessoa.getTelefone());
            stmt.setString(4, pessoa.getEmail());
            stmt.setString(5, pessoa.getCpf());
            stmt.setString(6, pessoa.getCnpj());
            stmt.setString(7, pessoa.getEndereco());
            stmt.setString(8, pessoa.getBairro());
            stmt.setString(9, pessoa.getCidade());
            stmt.setString(10, pessoa.getEstado());
            stmt.setString(11, pessoa.getCep());
            stmt.setInt(12, pessoa.getId());
            
            stmt.executeUpdate();
            
            logger.info("Pessoa atualizada com sucesso: " + pessoa.getNome());
        } catch (SQLException e) {
            logger.error("Erro ao atualizar pessoa: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }
    
    public void remove(String nome) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "DELETE FROM pessoas WHERE nome = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            
            stmt.executeUpdate();
            
            logger.info("Pessoa removida com sucesso: " + nome);
        } catch (SQLException e) {
            logger.error("Erro ao remover pessoa: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }
    
    public List<Pessoa> lista() throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Pessoa> lista = new ArrayList<>();
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "SELECT id, nome, tipo_pessoa, telefone, email, cpf, cnpj, endereco, bairro, cidade, estado, cep FROM pessoas ORDER BY nome";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setId(rs.getInt("id"));
                pessoa.setNome(rs.getString("nome"));
                pessoa.setTipoPessoa(rs.getString("tipo_pessoa"));
                pessoa.setTelefone(rs.getString("telefone"));
                pessoa.setEmail(rs.getString("email"));
                pessoa.setCpf(rs.getString("cpf"));
                pessoa.setCnpj(rs.getString("cnpj"));
                pessoa.setEndereco(rs.getString("endereco"));
                pessoa.setBairro(rs.getString("bairro"));
                pessoa.setCidade(rs.getString("cidade"));
                pessoa.setEstado(rs.getString("estado"));
                pessoa.setCep(rs.getString("cep"));
                lista.add(pessoa);
            }
        } catch (SQLException e) {
            logger.error("Erro ao listar pessoas: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, rs);
        }
        
        return lista;
    }
    
    public List<Pessoa> buscar(String termo) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Pessoa> lista = new ArrayList<>();
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "SELECT id, nome, tipo_pessoa, telefone, email, cpf, cnpj, endereco, bairro, cidade, estado, cep FROM pessoas WHERE nome LIKE ? OR id = ? ORDER BY nome";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + termo + "%");
            
            try {
                stmt.setInt(2, Integer.parseInt(termo));
            } catch (NumberFormatException e) {
                stmt.setInt(2, 0);
            }
            
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setId(rs.getInt("id"));
                pessoa.setNome(rs.getString("nome"));
                pessoa.setTipoPessoa(rs.getString("tipo_pessoa"));
                pessoa.setTelefone(rs.getString("telefone"));
                pessoa.setEmail(rs.getString("email"));
                pessoa.setCpf(rs.getString("cpf"));
                pessoa.setCnpj(rs.getString("cnpj"));
                pessoa.setEndereco(rs.getString("endereco"));
                pessoa.setBairro(rs.getString("bairro"));
                pessoa.setCidade(rs.getString("cidade"));
                pessoa.setEstado(rs.getString("estado"));
                pessoa.setCep(rs.getString("cep"));
                lista.add(pessoa);
            }
        } catch (SQLException e) {
            logger.error("Erro ao buscar pessoas: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, rs);
        }
        
        return lista;
    }
    
    private void fecharRecursos(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            logger.error("Erro ao fechar recursos: " + e.getMessage(), e);
        }
    }
}
