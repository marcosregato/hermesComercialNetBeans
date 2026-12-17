package com.br.hermescomercialnetbeans.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Utilitários de interface para criação de componentes Swing com estilo uniforme.
 * @author marcos
 */
public final class ViewUtils {

    private ViewUtils() {
        // utilitário estático
    }

    public static JButton criarBotao(String texto, Color cor) {
        return criarBotao(texto, cor, FontConfig.getFonteBotao());
    }

    public static JButton criarBotao(String texto, Color cor, Font fonte) {
        JButton botao = new JButton(texto);
        botao.setFont(fonte);
        botao.setForeground(Color.DARK_GRAY);
        botao.setBackground(cor);
        botao.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        padronizarTamanhoIdeal(botao, 120, 42);
        botao.setFocusPainted(false);
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botao.setBackground(cor.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botao.setBackground(cor);
            }
        });
        return botao;
    }

    public static JButton criarBotaoRedondo(String texto, Color cor) {
        return criarBotaoRedondo(texto, cor, FontConfig.getFontePersonalizada(16, Font.BOLD));
    }

    public static JButton criarBotaoRedondo(String texto, Color cor, Font fonte) {
        JButton botao = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2d.setColor(getForeground());
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - fm.getDescent();
                g2d.drawString(getText(), x, y);
                g2d.dispose();
            }
        };
        botao.setFont(fonte);
        botao.setForeground(Color.DARK_GRAY);
        botao.setBackground(cor);
        botao.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        padronizarTamanhoIdeal(botao, 140, 46);
        botao.setFocusPainted(false);
        botao.setContentAreaFilled(false);
        botao.setOpaque(false);
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botao.setBackground(cor.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                botao.setBackground(cor);
            }
            @Override
            public void mousePressed(MouseEvent e) {
                botao.setBackground(cor.darker());
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                botao.setBackground(cor.brighter());
            }
        });
        return botao;
    }

    private static void padronizarTamanhoIdeal(JButton botao, int minWidth, int minHeight) {
        FontMetrics fm = botao.getFontMetrics(botao.getFont());
        int largura = fm.stringWidth(botao.getText()) + 44;
        int altura = fm.getHeight() + 18;
        int larguraFinal = Math.max(minWidth, largura);
        int alturaFinal = Math.max(minHeight, altura);
        botao.setPreferredSize(new Dimension(larguraFinal, alturaFinal));
        botao.setMinimumSize(new Dimension(larguraFinal, alturaFinal));
    }

    public static JTextField criarCampoTexto(String textoInicial, int columns) {
        JTextField campo = textoInicial != null ? new JTextField(textoInicial, columns) : new JTextField(columns);
        campo.setFont(FontConfig.getFonteCampoTexto());
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(41, 128, 185), 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return campo;
    }

    public static JTextField criarCampoTexto(int columns) {
        return criarCampoTexto(null, columns);
    }

    public static JPasswordField criarCampoSenha(int columns) {
        JPasswordField campo = new JPasswordField(columns);
        campo.setFont(FontConfig.getFonteCampoTexto());
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(41, 128, 185), 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        campo.setEchoChar('•');
        return campo;
    }
}
