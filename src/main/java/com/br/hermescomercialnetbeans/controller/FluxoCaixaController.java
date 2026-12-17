package com.br.hermescomercialnetbeans.controller;

import com.br.hermescomercialnetbeans.dao.FluxoCaixaDao;
import com.br.hermescomercialnetbeans.model.FluxoCaixa;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.SQLException;

public class FluxoCaixaController {
    
    private static final Logger logger = LogManager.getLogger(FluxoCaixaController.class);
    private FluxoCaixaDao fluxoCaixaDao;
    
    public FluxoCaixaController() {
        this.fluxoCaixaDao = new FluxoCaixaDao();
    }
    
    public void actionBtSalvar(FluxoCaixa fluxo) {
        try {
            fluxoCaixaDao.salvar(fluxo);
            logger.info("Fluxo de caixa salvo com sucesso");
        } catch (SQLException e) {
            logger.error("Erro ao salvar fluxo de caixa: " + e.getMessage(), e);
        }
    }
}
