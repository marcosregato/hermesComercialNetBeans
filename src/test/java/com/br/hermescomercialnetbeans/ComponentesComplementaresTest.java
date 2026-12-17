package com.br.hermescomercialnetbeans;

import com.br.hermescomercialnetbeans.connectionDB.ConnectionBD;
import com.br.hermescomercialnetbeans.controller.FluxoCaixaController;
import com.br.hermescomercialnetbeans.model.FluxoCaixa;
import com.br.hermescomercialnetbeans.model.Pessoa;
import com.br.hermescomercialnetbeans.utils.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ComponentesComplementaresTest {

    @Test
    @DisplayName("Deve preencher e representar Pessoa")
    void deveTestarPessoa() {
        Pessoa pessoa = new Pessoa("Maria", "CLIENTE");
        pessoa.setId(7);
        pessoa.setTelefone("123");
        pessoa.setEmail("maria@teste.com");
        pessoa.setCpf("111");
        pessoa.setCnpj("222");
        pessoa.setEndereco("Rua A");
        pessoa.setBairro("Centro");
        pessoa.setCidade("Cidade");
        pessoa.setEstado("SP");
        pessoa.setCep("00000-000");

        assertEquals(7, pessoa.getId());
        assertEquals("Maria", pessoa.getNome());
        assertEquals("CLIENTE", pessoa.getTipoPessoa());
        assertTrue(pessoa.toString().contains("Maria"));
    }

    @Test
    @DisplayName("Deve preencher e representar FluxoCaixa")
    void deveTestarFluxoCaixa() {
        FluxoCaixa fluxo = new FluxoCaixa("Venda", "ENTRADA", "100,00", "2026-12-17");
        fluxo.setId(3);

        assertEquals(3, fluxo.getId());
        assertEquals("Venda", fluxo.getDescricao());
        assertEquals("ENTRADA", fluxo.getTipo());
        assertEquals("100,00", fluxo.getValor());
        assertEquals("2026-12-17", fluxo.getData());
        assertTrue(fluxo.toString().contains("Venda"));
    }

    @Test
    @DisplayName("Deve criar componentes padrão com ViewUtils")
    void deveTestarViewUtils() {
        JButton botao = ViewUtils.criarBotao("Salvar", Color.BLUE);
        JTextField campo = ViewUtils.criarCampoTexto("Inicial", 10);
        JPasswordField senha = ViewUtils.criarCampoSenha(10);

        assertEquals("Salvar", botao.getText());
        assertEquals("Inicial", campo.getText());
        assertNotNull(senha);
        assertTrue(botao.getPreferredSize().width >= 120);
        assertTrue(campo.getPreferredSize().height > 0);
    }

    @Test
    @DisplayName("Deve criar painel responsivo e identificar dispositivo")
    void deveTestarResponsiveUI() {
        JPanel painel = ResponsiveUI.createResponsivePanel(new BorderLayout());

        assertNotNull(painel);
        assertEquals(1, painel.getComponentListeners().length);
        assertEquals(ResponsiveUI.DeviceType.MOBILE, ResponsiveUI.getDeviceType(700));
        assertEquals(ResponsiveUI.DeviceType.DESKTOP, ResponsiveUI.getDeviceType(1100));
        assertEquals(ResponsiveUI.DeviceType.LARGE, ResponsiveUI.getDeviceType(1300));
    }

    @Test
    @DisplayName("Deve registrar operações no SystemLogger")
    void deveTestarSystemLogger() {
        SystemLogger logger = SystemLogger.getInstance();
        logger.clearBuffer();
        logger.info("Teste");
        logger.warn("Aviso");
        logger.error("Erro");

        assertTrue(logger.getBufferSize() >= 3);
        assertSame(logger, SystemLogger.getInstance());
    }

    @Test
    @DisplayName("Deve manter singleton da conexão")
    void deveTestarConnectionBD() {
        ConnectionBD primeiro = ConnectionBD.getInstance();
        ConnectionBD segundo = ConnectionBD.getInstance();

        assertNotNull(primeiro);
        assertSame(primeiro, segundo);
    }

    @Test
    @DisplayName("Deve criar controller de fluxo sem erro")
    void deveTestarFluxoCaixaController() {
        FluxoCaixaController controller = new FluxoCaixaController();

        assertNotNull(controller);
        assertDoesNotThrow(() -> controller.actionBtSalvar(
            new FluxoCaixa("Teste", "ENTRADA", "10", "2026-12-17")));
    }

    @Test
    @DisplayName("Deve rejeitar dados inválidos do cupom")
    void deveTestarEmissorCupomFiscalNovo() {
        EmissorCupomFiscalNovo emissor = new EmissorCupomFiscalNovo();

        assertThrows(IllegalArgumentException.class,
            () -> emissor.emitirCupom(null, List.of()));
    }
}
