package com.br.hermescomercialnetbeans.view;

import com.br.hermescomercialnetbeans.model.Usuario;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class TelasComponentesFaltantesTest {

    @Test
    @DisplayName("Deve criar tela de estoque com componentes")
    void deveCriarTelaEstoque() throws Exception {
        assertTelaValida(() -> new TelaEstoque(), "Controle de Estoque");
    }

    @Test
    @DisplayName("Deve criar tela de produtos com componentes")
    void deveCriarTelaProduto() throws Exception {
        assertTelaValida(() -> new TelaProduto(), "Cadastro de Produtos");
    }

    @Test
    @DisplayName("Deve criar configuração de impressora com componentes")
    void deveCriarConfiguracaoImpressora() throws Exception {
        assertTelaValida(TelaConfiguracaoImpressora::new, "Configuração de Impressora");
    }

    @Test
    @DisplayName("Deve criar controle de caixa legado com componentes")
    void deveCriarControleCaixa() throws Exception {
        assertTelaValida(() -> new TelaControleCaixa(new Usuario()), "Controle de Caixa");
    }

    @Test
    @DisplayName("Deve criar controle de caixa novo com componentes")
    void deveCriarControleCaixaNova() throws Exception {
        assertTelaValida(() -> new TelaControleCaixaNova(new Usuario()), "Controle de Caixa");
    }

    @Test
    @DisplayName("Deve criar venda nova com componentes")
    void deveCriarVendaNova() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(1);
        usuario.setNome("Teste");
        assertTelaValida(() -> new TelaVendaNova(usuario), "Ponto de Venda - PDV");
    }

    @Test
    @DisplayName("Deve criar telas específicas de usuário")
    void deveCriarTelasEspecificasUsuario() throws Exception {
        int[] abas = {
            TelaUsuario.ABA_DADOS_BASICOS,
            TelaUsuario.ABA_FUNCIONARIO,
            TelaUsuario.ABA_CLIENTE,
            TelaUsuario.ABA_FORNECEDOR
        };

        for (int aba : abas) {
            SwingUtilities.invokeAndWait(() -> {
                TelaUsuario tela = new TelaUsuario(aba);
                assertTrue(tela.getContentPane().getComponentCount() > 0);
                assertTrue(tela.getTitle().startsWith("Usuários -"));
                tela.dispose();
            });
        }
    }

    private void assertTelaValida(Instanciador instanciador, String titulo) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JInternalFrame tela = instanciador.criar();
            assertNotNull(tela);
            assertEquals(titulo, tela.getTitle());
            assertTrue(tela.getContentPane().getComponentCount() > 0);
            assertTrue(contarComponentes(tela.getContentPane()) > 5);
            tela.dispose();
        });
    }

    private int contarComponentes(Container container) {
        int total = 0;
        for (Component componente : container.getComponents()) {
            total++;
            if (componente instanceof Container filho) {
                total += contarComponentes(filho);
            }
        }
        return total;
    }

    @FunctionalInterface
    private interface Instanciador {
        JInternalFrame criar();
    }
}
