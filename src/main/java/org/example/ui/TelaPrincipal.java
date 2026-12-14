/**
 * Tela inicial da interface gráfica do Batalha Naval.
 * @author leticiaGrazielly
 */

package org.example.ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import org.example.Main;

public class TelaPrincipal {

    public static void main(String[] args) {
        int maxJogadas = 10;

        if (args.length > 0) {
            try {
                maxJogadas = Integer.parseInt(args[0]);

                if (maxJogadas <= 0) {
                    System.err.println("O limite de jogadas deve ser maior que zero.");
                    return;
                }
            } catch (NumberFormatException erro) {
                System.err.println("Informe o limite como um número inteiro.");
                return;
            }
        }

        final int limiteJogadas = maxJogadas;

        JFrame frmPrincipal = new JFrame("Batalha Naval");
        frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmPrincipal.setSize(600, 350);
        frmPrincipal.setLocationRelativeTo(null);

        JPanel pnlPrincipal = new JPanel(new BorderLayout(10, 10));
        JPanel pnlBotoes = new JPanel(new FlowLayout());
        JPanel pnlRodape = new JPanel(new BorderLayout());

        JLabel lblTitulo = new JLabel("BATALHA NAVAL", SwingConstants.CENTER);
        JLabel lblInstrucao = new JLabel(
                "Clique em Iniciar para começar.",
                SwingConstants.CENTER
        );
        JLabel lblLimite = new JLabel(
                "Limite: " + maxJogadas + " jogadas por jogador",
                SwingConstants.CENTER
        );

        JButton btnIniciar = new JButton("Iniciar partida");
        JButton btnSair = new JButton("Sair");

        btnIniciar.addActionListener(e -> {
            Main.inicializaJogo();
            new JanelaPartida(
                limiteJogadas,
                Main.jogador2.getTabuleiro(),
                "Você",
                Main.jogador2.getNickname()
            );
        });

        btnSair.addActionListener(e -> frmPrincipal.dispose());

        pnlBotoes.add(btnIniciar);
        pnlBotoes.add(btnSair);
        pnlRodape.add(lblLimite, BorderLayout.NORTH);
        pnlRodape.add(pnlBotoes, BorderLayout.SOUTH);

        pnlPrincipal.add(lblTitulo, BorderLayout.NORTH);
        pnlPrincipal.add(lblInstrucao, BorderLayout.CENTER);
        pnlPrincipal.add(pnlRodape, BorderLayout.SOUTH);

        frmPrincipal.setContentPane(pnlPrincipal);
        frmPrincipal.setVisible(true);
    }
}