/**
 * Janela que apresenta o tabuleiro e as informações da partida.
 * @author leticiaGrazielly
 */

package org.example.ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class JanelaPartida {
    private final JFrame frmPartida;
    private final int maxJogadas;
    private final String nomeJogador1;
    private final String nomeJogador2;
    private final JLabel lblTurno;
    private final JLabel lblResumoJogador1;
    private final JLabel lblResumoJogador2;
    private final JLabel lblMensagem;

    public JanelaPartida(int maxJogadas, JPanel pnlTabuleiroRecebido, String nomeJogador1, String nomeJogador2) {
        this.maxJogadas = maxJogadas;

        this.nomeJogador1 = nomeJogador1;
        this.nomeJogador2 = nomeJogador2;
        frmPartida = new JFrame("Batalha Naval - Partida");
        frmPartida.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmPartida.setSize(800, 600);
        frmPartida.setLocationRelativeTo(null);

        JPanel pnlPrincipal = new JPanel(new BorderLayout(10, 10));
        JPanel pnlResumo = new JPanel(new GridLayout(3, 1, 5, 5));
        JPanel pnlAreaTabuleiro = new JPanel(new BorderLayout());
        JPanel pnlRodape = new JPanel(new BorderLayout(8, 8));

        lblTurno = new JLabel(
            "Sua vez: escolha uma posição no tabuleiro do computador.",
            SwingConstants.CENTER
        );
        lblResumoJogador1 = new JLabel(
                nomeJogador1 + " - jogadas: 0 / " + maxJogadas + " - acertos: 0",
                SwingConstants.CENTER
        );

        lblResumoJogador2 = new JLabel(
                nomeJogador2 + " - jogadas: 0 / " + maxJogadas + " - acertos: 0",
                SwingConstants.CENTER
        );
        lblMensagem = new JLabel(
                "O tabuleiro de ataque será conectado na próxima etapa.",
                SwingConstants.CENTER
        );

        JButton btnFecharPartida = new JButton("Fechar partida");
        btnFecharPartida.addActionListener(e -> frmPartida.dispose());

        pnlResumo.add(lblTurno);
        pnlResumo.add(lblResumoJogador1);
        pnlResumo.add(lblResumoJogador2);

        if (pnlTabuleiroRecebido == null) {
            JLabel lblAguardandoTabuleiro = new JLabel(
                    "O tabuleiro será conectado na integração.",
                    SwingConstants.CENTER
            );
            pnlAreaTabuleiro.add(lblAguardandoTabuleiro, BorderLayout.CENTER);
        } else {
            pnlAreaTabuleiro.add(pnlTabuleiroRecebido, BorderLayout.CENTER);
        }

        pnlRodape.add(lblMensagem, BorderLayout.CENTER);
        pnlRodape.add(btnFecharPartida, BorderLayout.EAST);

        pnlPrincipal.add(pnlResumo, BorderLayout.NORTH);
        pnlPrincipal.add(pnlAreaTabuleiro, BorderLayout.CENTER);
        pnlPrincipal.add(pnlRodape, BorderLayout.SOUTH);

        frmPartida.setContentPane(pnlPrincipal);
        frmPartida.setVisible(true);
    }

    public void atualizarStatus(
        String jogadorAtual,
        int jogadasJogador1,
        int acertosJogador1,
        int jogadasJogador2,
        int acertosJogador2,
        String mensagem
    ) {
        lblTurno.setText("Vez de: " + jogadorAtual);

        lblResumoJogador1.setText(
                nomeJogador1 + " - jogadas: " + jogadasJogador1 + " / " + maxJogadas
                        + " - acertos: " + acertosJogador1
        );

        lblResumoJogador2.setText(
                nomeJogador2 + " - jogadas: " + jogadasJogador2 + " / " + maxJogadas
                        + " - acertos: " + acertosJogador2
        );

        lblMensagem.setText(mensagem);
    }

    public void mostrarResultado(
        String textoResultado,
        int acertosJogador1,
        int acertosJogador2
    ) {
        JPanel pnlResultado = new JPanel(new BorderLayout(10, 10));
        JPanel pnlInformacoes = new JPanel(new GridLayout(3, 1, 5, 5));

        JLabel lblTituloResultado = new JLabel(
                "Resultado da partida",
                SwingConstants.CENTER
        );
        JLabel lblResultado = new JLabel(textoResultado, SwingConstants.CENTER);
        JLabel lblPlacar = new JLabel(
                nomeJogador1 + " - acertos: " + acertosJogador1
                        + " | " + nomeJogador2 + " - acertos: " + acertosJogador2,
                SwingConstants.CENTER
        );

        JButton btnFecharResultado = new JButton("Fechar partida");
        btnFecharResultado.addActionListener(e -> frmPartida.dispose());

        pnlInformacoes.add(lblTituloResultado);
        pnlInformacoes.add(lblResultado);
        pnlInformacoes.add(lblPlacar);

        pnlResultado.add(pnlInformacoes, BorderLayout.CENTER);
        pnlResultado.add(btnFecharResultado, BorderLayout.SOUTH);

        frmPartida.setContentPane(pnlResultado);
        frmPartida.revalidate();
        frmPartida.repaint();
    }
}