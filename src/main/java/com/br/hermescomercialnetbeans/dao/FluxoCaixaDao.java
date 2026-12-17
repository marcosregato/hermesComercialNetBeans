package com.br.hermescomercialnetbeans.dao;

import com.br.hermescomercialnetbeans.connectionDB.PostgreSQLConnection;
import com.br.hermescomercialnetbeans.model.FluxoCaixa;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FluxoCaixaDao {
    
    private static final Logger logger = LogManager.getLogger(FluxoCaixaDao.class);
    
    public FluxoCaixaDao() {
    }
    
    public void salvar(FluxoCaixa fluxoCaixa) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "INSERT INTO fluxo_caixa (descricao, tipo, valor, data) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setString(1, fluxoCaixa.getDescricao());
            stmt.setString(2, fluxoCaixa.getTipo());
            stmt.setString(3, fluxoCaixa.getValor());
            stmt.setString(4, fluxoCaixa.getData());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                fluxoCaixa.setId(rs.getInt(1));
            }
            
            logger.info("Fluxo de caixa salvo com sucesso");
        } catch (SQLException e) {
            logger.error("Erro ao salvar fluxo de caixa: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, null);
        }
    }
    
    public List<FluxoCaixa> listar() throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<FluxoCaixa> lista = new ArrayList<>();
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "SELECT id, descricao, tipo, valor, data FROM fluxo_caixa ORDER BY data DESC";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                FluxoCaixa fluxo = new FluxoCaixa();
                fluxo.setId(rs.getInt("id"));
                fluxo.setDescricao(rs.getString("descricao"));
                fluxo.setTipo(rs.getString("tipo"));
                fluxo.setValor(rs.getString("valor"));
                fluxo.setData(rs.getString("data"));
                lista.add(fluxo);
            }
        } catch (SQLException e) {
            logger.error("Erro ao listar fluxo de caixa: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, rs);
        }
        
        return lista;
    }
    
    public List<FluxoCaixa> buscarEntraSaida(String tipo) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<FluxoCaixa> lista = new ArrayList<>();
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "SELECT id, descricao, tipo, valor, data FROM fluxo_caixa WHERE tipo = ? ORDER BY data DESC";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, tipo);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                FluxoCaixa fluxo = new FluxoCaixa();
                fluxo.setId(rs.getInt("id"));
                fluxo.setDescricao(rs.getString("descricao"));
                fluxo.setTipo(rs.getString("tipo"));
                fluxo.setValor(rs.getString("valor"));
                fluxo.setData(rs.getString("data"));
                lista.add(fluxo);
            }
        } catch (SQLException e) {
            logger.error("Erro ao buscar fluxo por tipo: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, rs);
        }
        
        return lista;
    }
    
    public List<FluxoCaixa> buscarData(String dataInicio, String dataFim) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<FluxoCaixa> lista = new ArrayList<>();
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "SELECT id, descricao, tipo, valor, data FROM fluxo_caixa WHERE data BETWEEN ? AND ? ORDER BY data DESC";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, dataInicio);
            stmt.setString(2, dataFim);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                FluxoCaixa fluxo = new FluxoCaixa();
                fluxo.setId(rs.getInt("id"));
                fluxo.setDescricao(rs.getString("descricao"));
                fluxo.setTipo(rs.getString("tipo"));
                fluxo.setValor(rs.getString("valor"));
                fluxo.setData(rs.getString("data"));
                lista.add(fluxo);
            }
        } catch (SQLException e) {
            logger.error("Erro ao buscar fluxo por data: " + e.getMessage(), e);
            throw e;
        } finally {
            fecharRecursos(conn, stmt, rs);
        }
        
        return lista;
    }
    
    public List<FluxoCaixa> buscarEntraSaidaData(String tipo, String dataInicio, String dataFim) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<FluxoCaixa> lista = new ArrayList<>();
        
        try {
            conn = PostgreSQLConnection.getConnection();
            String sql = "SELECT id, descricao, tipo, valor, data FROM fluxo_caixa WHERE tipo = ? AND data BETWEEN ? AND ? ORDER BY data DESC";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, tipo);
            stmt.setString(2, dataInicio);
            stmt.setString(3, dataFim);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                FluxoCaixa fluxo = new FluxoCaixa();
                fluxo.setId(rs.getInt("id"));
                fluxo.setDescricao(rs.getString("descricao"));
                fluxo.setTipo(rs.getString("tipo"));
                fluxo.setValor(rs.getString("valor"));
                fluxo.setData(rs.getString("data"));
                lista.add(fluxo);
            }
        } catch (SQLException e) {
            logger.error("Erro ao buscar fluxo por tipo e data: " + e.getMessage(), e);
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
