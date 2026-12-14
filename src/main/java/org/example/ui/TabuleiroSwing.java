package org.example.ui;

import org.example.Compartimento;
import org.example.Tabuleiro;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.function.Consumer;

/**
 * Grade clicável para registrar tiros contra o tabuleiro de um adversário.
 * Não altera as classes do modelo original. A matriz recebida é consultada
 * somente para decidir se cada tiro acertou ou errou.
 * @author Iarley Jesus
 */
public class TabuleiroSwing extends JPanel {
    public enum TipoResultado { ACERTO, AGUA, REPETIDA, FORA_DO_TABULEIRO, JOGO_ENCERRADO }

    public static final class ResultadoJogada {
        private final TipoResultado tipo;
        private final int linha;
        private final int coluna;
        private final char simboloNavio;
        private final int acertos;
        private final int totalPartes;

        private ResultadoJogada(TipoResultado tipo, int linha, int coluna,
                                 char simboloNavio, int acertos, int totalPartes) {
            this.tipo = tipo;
            this.linha = linha;
            this.coluna = coluna;
            this.simboloNavio = simboloNavio;
            this.acertos = acertos;
            this.totalPartes = totalPartes;
        }

        public TipoResultado getTipo() { return tipo; }
        public int getLinha() { return linha; }
        public int getColuna() { return coluna; }
        public char getSimboloNavio() { return simboloNavio; }
        public int getAcertos() { return acertos; }
        public int getTotalPartes() { return totalPartes; }
        public boolean consumiuJogada() {
            return tipo == TipoResultado.ACERTO || tipo == TipoResultado.AGUA;
        }
    }

    private final Compartimento[][] matrizAlvo;
    private final JButton[][] btnCasas;
    private final boolean[][] tirosFeitos;
    private final JLabel lblMensagem;
    private final Consumer<ResultadoJogada> aoJogar;
    private final int linhas;
    private final int colunas;
    private final int totalPartes;
    private int acertos;
    private boolean encerrado;

    /** Cria o tabuleiro sem callback externo. */
    public TabuleiroSwing(Tabuleiro alvo) {
        this(alvo, resultado -> { });
    }

    /**
     * @param alvo modelo do tabuleiro que será atacado
     * @param aoJogar callback chamado após qualquer tentativa, inclusive inválida
     */
    public TabuleiroSwing(Tabuleiro alvo, Consumer<ResultadoJogada> aoJogar) {
        if (alvo == null || alvo.getMatriz() == null || alvo.getMatriz().length == 0
                || alvo.getMatriz()[0] == null || alvo.getMatriz()[0].length == 0) {
            throw new IllegalArgumentException("O tabuleiro precisa estar inicializado.");
        }
        this.matrizAlvo = alvo.getMatriz();
        this.linhas = matrizAlvo.length;
        this.colunas = matrizAlvo[0].length;
        this.btnCasas = new JButton[linhas][colunas];
        this.tirosFeitos = new boolean[linhas][colunas];
        this.lblMensagem = new JLabel("Clique em uma casa para disparar.", JLabel.CENTER);
        this.aoJogar = aoJogar == null ? resultado -> { } : aoJogar;
        this.totalPartes = contarPartesNavio();

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel lblTitulo = new JLabel("Tabuleiro de ataque", JLabel.CENTER);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 18f));
        add(lblTitulo, BorderLayout.NORTH);
        add(criarGrade(), BorderLayout.CENTER);
        lblMensagem.setFont(lblMensagem.getFont().deriveFont(Font.PLAIN, 14f));
        add(lblMensagem, BorderLayout.SOUTH);
    }

    private JPanel criarGrade() {
        JPanel pnlGrade = new JPanel(new GridLayout(linhas + 1, colunas + 1, 2, 2));
        pnlGrade.add(new JLabel("", JLabel.CENTER));
        for (int c = 0; c < colunas; c++) pnlGrade.add(new JLabel(Integer.toString(c + 1), JLabel.CENTER));
        for (int r = 0; r < linhas; r++) {
            pnlGrade.add(new JLabel(Character.toString((char) ('A' + r)), JLabel.CENTER));
            for (int c = 0; c < colunas; c++) {
                final int linha = r;
                final int coluna = c;
                JButton btnCasa = new JButton("·");
                btnCasa.setBackground(new Color(190, 225, 245));
                btnCasa.setOpaque(true);
                btnCasa.setFocusPainted(false);
                btnCasa.setToolTipText("Linha " + (char) ('A' + r) + ", coluna " + (c + 1));
                btnCasa.addActionListener(event -> atirar(linha, coluna));
                btnCasas[r][c] = btnCasa;
                pnlGrade.add(btnCasa);
            }
        }
        return pnlGrade;
    }

    /**
     * Registra um tiro. Índices começam em zero (A1 = 0, 0).
     * Jogadas fora do tabuleiro e repetidas não consomem turno.
     */
    public ResultadoJogada atirar(int linha, int coluna) {
        TipoResultado tipo;
        char simbolo = ' ';

        if (encerrado) {
            tipo = TipoResultado.JOGO_ENCERRADO;
        } else if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
            tipo = TipoResultado.FORA_DO_TABULEIRO;
        } else if (tirosFeitos[linha][coluna]) {
            tipo = TipoResultado.REPETIDA;
        } else {
            tirosFeitos[linha][coluna] = true;
            Compartimento compartimento = matrizAlvo[linha][coluna];
            JButton btnCasa = btnCasas[linha][coluna];
            btnCasa.setEnabled(false);
            if (compartimento == null) {
                tipo = TipoResultado.AGUA;
                btnCasa.setText("○");
                btnCasa.setBackground(new Color(220, 235, 245));
                lblMensagem.setText("Água em " + coordenada(linha, coluna) + ".");
            } else {
                tipo = TipoResultado.ACERTO;
                simbolo = compartimento.getNavio().getSimbolo();
                acertos++;
                btnCasa.setText("✕");
                btnCasa.setBackground(new Color(245, 150, 145));
                lblMensagem.setText("Acertou " + simbolo + " em " + coordenada(linha, coluna)
                        + " — " + acertos + "/" + totalPartes + ".");
                if (totalPartes > 0 && acertos >= totalPartes) {
                    encerrado = true;
                    lblMensagem.setText("Vitória! Toda a frota foi atingida.");
                }
            }
        }

        if (tipo == TipoResultado.REPETIDA) {
            lblMensagem.setText("Essa casa já recebeu um tiro. Escolha outra.");
        } else if (tipo == TipoResultado.FORA_DO_TABULEIRO) {
            lblMensagem.setText("Coordenada fora do tabuleiro.");
        } else if (tipo == TipoResultado.JOGO_ENCERRADO) {
            lblMensagem.setText("A partida já terminou.");
        }

        ResultadoJogada resultado = new ResultadoJogada(tipo, linha, coluna, simbolo, acertos, totalPartes);
        aoJogar.accept(resultado);
        return resultado;
    }

    /** Libera a pnlGrade para uma nova partida usando o mesmo modelo de alvo. */
    public void reiniciar() {
        acertos = 0;
        encerrado = false;
        for (int r = 0; r < linhas; r++) {
            for (int c = 0; c < colunas; c++) {
                tirosFeitos[r][c] = false;
                btnCasas[r][c].setText("·");
                btnCasas[r][c].setEnabled(true);
                btnCasas[r][c].setBackground(new Color(190, 225, 245));
            }
        }
        lblMensagem.setText("Clique em uma casa para disparar.");
    }

    private int contarPartesNavio() {
        int total = 0;
        for (Compartimento[] linha : matrizAlvo) {
            if (linha == null) continue;
            for (Compartimento compartimento : linha) if (compartimento != null) total++;
        }
        return total;
    }

    private String coordenada(int linha, int coluna) {
        return (char) ('A' + linha) + Integer.toString(coluna + 1);
    }
}
