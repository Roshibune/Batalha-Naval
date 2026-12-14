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
import org.example.Main;
import java.util.Random;

public class JanelaPartida {
    private final JFrame frmPartida;
    private final int maxJogadas;
    private final String nomeJogador1;
    private final String nomeJogador2;
    private final JLabel lblTurno;
    private final JLabel lblResumoJogador1;
    private final JLabel lblResumoJogador2;
    private final JLabel lblMensagem;
    private int jogadasJogador1 = 0;
    private int acertosJogador1 = 0;
    private int jogadasJogador2 = 0;
    private int acertosJogador2 = 0;
    private final Random sorteio = new Random();
    private final boolean[][] tirosDoComputador =
        new boolean[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];

    public JanelaPartida(int maxJogadas, org.example.Tabuleiro tabuleiroComputador, String nomeJogador1, String nomeJogador2) {
        this.maxJogadas = maxJogadas;

        this.nomeJogador1 = nomeJogador1;
        this.nomeJogador2 = nomeJogador2;
        TabuleiroSwing pnlTabuleiroAtaque =
            new TabuleiroSwing(tabuleiroComputador, this::processarJogadaHumana);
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

        pnlAreaTabuleiro.add(pnlTabuleiroAtaque, BorderLayout.CENTER);

        pnlRodape.add(lblMensagem, BorderLayout.CENTER);
        pnlRodape.add(btnFecharPartida, BorderLayout.EAST);

        pnlPrincipal.add(pnlResumo, BorderLayout.NORTH);
        pnlPrincipal.add(pnlAreaTabuleiro, BorderLayout.CENTER);
        pnlPrincipal.add(pnlRodape, BorderLayout.SOUTH);

        frmPartida.setContentPane(pnlPrincipal);
        frmPartida.setVisible(true);
    }

    private void processarJogadaHumana(TabuleiroSwing.ResultadoJogada resultado) {
        if (!resultado.consumiuJogada()) {
            return;
        }

        jogadasJogador1++;

        if (resultado.getTipo() == TabuleiroSwing.TipoResultado.ACERTO) {
            acertosJogador1++;
        }

        String mensagemJogador =
            resultado.getTipo() == TabuleiroSwing.TipoResultado.ACERTO
                    ? "Você acertou uma parte de navio."
                    : "Você acertou água.";

        boolean computadorAcertou = realizarJogadaComputador();

        String mensagemComputador = computadorAcertou
                ? "O computador acertou uma parte do seu navio."
                : "O computador acertou água.";

        if (acertosJogador1 >= resultado.getTotalPartes()
            || acertosJogador2 >= resultado.getTotalPartes()) {

            String resultadoFinal;

            if (acertosJogador1 > acertosJogador2) {
                resultadoFinal = "Você venceu!";
            } else if (acertosJogador1 < acertosJogador2) {
                resultadoFinal = "O computador venceu!";
            } else {
                resultadoFinal = "Empate!";
            }

            mostrarResultado(
                resultadoFinal,
                acertosJogador1,
                acertosJogador2
            );
            return;
        }

        if (jogadasJogador1 >= maxJogadas
            && jogadasJogador2 >= maxJogadas) {

        String resultadoFinal;

        if (acertosJogador1 > acertosJogador2) {
            resultadoFinal = "Você venceu!";
        } else if (acertosJogador1 < acertosJogador2) {
            resultadoFinal = "O computador venceu!";
        } else {
            resultadoFinal = "Empate!";
        }

            mostrarResultado(
                    resultadoFinal,
                    acertosJogador1,
                    acertosJogador2
            );
            return;
        }

        atualizarStatus(
                "Sua vez: escolha uma posição no tabuleiro do computador.",
                jogadasJogador1,
                acertosJogador1,
                jogadasJogador2,
                acertosJogador2,
                mensagemJogador + " " + mensagemComputador
        );
    }

    private boolean realizarJogadaComputador() {
        int linha;
        int coluna;

        do {
            linha = sorteio.nextInt(Main.NLINHAS_TABULEIRO);
            coluna = sorteio.nextInt(Main.NCOLUNAS_TABULEIRO);
        } while (tirosDoComputador[linha][coluna]);

        tirosDoComputador[linha][coluna] = true;
        jogadasJogador2++;

        boolean acertou =
                Main.jogador1.getTabuleiro().getMatriz()[linha][coluna] != null;

        if (acertou) {
            acertosJogador2++;
        }

        return acertou;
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