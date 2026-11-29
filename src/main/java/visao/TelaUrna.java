package visao;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

import controlador.Apuracao;
import controlador.ControladorVotacao;
import controlador.EstadoUrna;
import controlador.Urna;
import modelo.Candidato;
import modelo.Cargo;
import repositorio.RepositorioVotos;

/** Tela da urna: mostra o que o eleitor digitou e tem o teclado. */
public class TelaUrna extends JFrame {

    private static final String CARD_VOTACAO = "VOTACAO";
    private static final String CARD_FIM = "FIM";

    private final Urna urna;
    private final ControladorVotacao controlador;
    private final Apuracao apuracao;
    private final RepositorioVotos repositorioVotos;

    private final CardLayout cartas = new CardLayout();
    private final JPanel areaTela = new JPanel(cartas);

    private final JLabel lblCargo = new JLabel(" ");
    private final JLabel lblNumero = new JLabel(" ");
    private final JLabel lblNome = new JLabel(" ");
    private final JLabel lblPartido = new JLabel(" ");
    private final JLabel lblMensagem = new JLabel(" ");

    public TelaUrna(Urna urna, ControladorVotacao controlador,
                    Apuracao apuracao, RepositorioVotos repositorioVotos) {
        super("Urna Cidadã - Simulador Educativo");
        this.urna = urna;
        this.controlador = controlador;
        this.apuracao = apuracao;
        this.repositorioVotos = repositorioVotos;

        montarTela();
        configurarTeclado();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);

        urna.iniciarSessao();
        atualizarTela();
    }

    private void montarTela() {
        JPanel raiz = new JPanel(new BorderLayout(12, 12));
        raiz.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        raiz.setBackground(new Color(0xD9D9D9));

        areaTela.setPreferredSize(new Dimension(520, 380));
        areaTela.add(criarPainelVotacao(), CARD_VOTACAO);
        areaTela.add(criarPainelFim(), CARD_FIM);

        raiz.add(areaTela, BorderLayout.CENTER);
        raiz.add(criarTeclado(), BorderLayout.EAST);
        setContentPane(raiz);
    }

    private JPanel criarPainelVotacao() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)));

        lblCargo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblNumero.setFont(new Font("Monospaced", Font.BOLD, 44));
        lblNome.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblPartido.setFont(new Font("SansSerif", Font.PLAIN, 18));
        lblMensagem.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblMensagem.setForeground(Color.DARK_GRAY);

        for (JLabel l : new JLabel[]{lblCargo, lblNumero, lblNome, lblPartido, lblMensagem}) {
            l.setAlignmentX(LEFT_ALIGNMENT);
        }

        p.add(lblCargo);
        p.add(javax.swing.Box.createVerticalStrut(18));
        p.add(lblNumero);
        p.add(javax.swing.Box.createVerticalStrut(18));
        p.add(lblNome);
        p.add(javax.swing.Box.createVerticalStrut(6));
        p.add(lblPartido);
        p.add(javax.swing.Box.createVerticalGlue());
        p.add(lblMensagem);
        return p;
    }

    private JPanel criarPainelFim() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
                BorderFactory.createEmptyBorder(40, 20, 20, 20)));

        JLabel fim = new JLabel("FIM", SwingConstants.CENTER);
        fim.setFont(new Font("SansSerif", Font.BOLD, 72));
        fim.setAlignmentX(CENTER_ALIGNMENT);

        JLabel msg = new JLabel("Seu voto foi registrado. Obrigado por participar!", SwingConstants.CENTER);
        msg.setFont(new Font("SansSerif", Font.PLAIN, 16));
        msg.setAlignmentX(CENTER_ALIGNMENT);

        JButton btnApuracao = new JButton("Ver apuração");
        btnApuracao.setAlignmentX(CENTER_ALIGNMENT);
        btnApuracao.addActionListener(e -> mostrarApuracao());

        JButton btnNova = new JButton("Nova votação");
        btnNova.setAlignmentX(CENTER_ALIGNMENT);
        btnNova.addActionListener(e -> novaVotacao());

        p.add(fim);
        p.add(javax.swing.Box.createVerticalStrut(16));
        p.add(msg);
        p.add(javax.swing.Box.createVerticalStrut(30));
        p.add(btnApuracao);
        p.add(javax.swing.Box.createVerticalStrut(10));
        p.add(btnNova);
        return p;
    }

    private JPanel criarTeclado() {
        JPanel teclado = new JPanel(new BorderLayout(0, 12));
        teclado.setBackground(new Color(0x2B2B2B));
        teclado.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel numeros = new JPanel(new GridLayout(4, 3, 8, 8));
        numeros.setOpaque(false);
        String[] ordem = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", ""};
        for (String t : ordem) {
            if (t.isEmpty()) {
                numeros.add(new JLabel());
            } else {
                JButton b = criarBotao(t, new Color(0x444444), Color.WHITE);
                b.addActionListener(e -> digitar(t));
                numeros.add(b);
            }
        }

        JPanel acoes = new JPanel(new GridLayout(1, 3, 8, 0));
        acoes.setOpaque(false);

        JButton branco = criarBotao("BRANCO", Color.WHITE, Color.BLACK);
        branco.addActionListener(e -> branco());
        JButton corrige = criarBotao("CORRIGE", new Color(0xF28C28), Color.BLACK);
        corrige.addActionListener(e -> corrige());
        JButton confirma = criarBotao("CONFIRMA", new Color(0x2E9E4F), Color.BLACK);
        confirma.addActionListener(e -> confirma());

        acoes.add(branco);
        acoes.add(corrige);
        acoes.add(confirma);

        teclado.add(numeros, BorderLayout.CENTER);
        teclado.add(acoes, BorderLayout.SOUTH);
        return teclado;
    }

    private JButton criarBotao(String texto, Color fundo, Color letra) {
        JButton b = new JButton(texto);
        b.setBackground(fundo);
        b.setForeground(letra);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, texto.length() > 1 ? 11 : 22));
        b.setMargin(new java.awt.Insets(2, 2, 2, 2));
        b.setPreferredSize(new Dimension(texto.length() > 1 ? 104 : 70, 52));
        return b;
    }

    /** Teclas do computador: 0-9, Enter (confirma) e Backspace (corrige). */
    private void configurarTeclado() {
        JComponent raiz = getRootPane();
        for (int i = 0; i <= 9; i++) {
            final String d = String.valueOf(i);
            raiz.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke(d.charAt(0)), "digito" + d);
            raiz.getActionMap().put("digito" + d, new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    digitar(d);
                }
            });
        }
        raiz.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ENTER"), "confirma");
        raiz.getActionMap().put("confirma", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                confirma();
            }
        });
        raiz.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("BACK_SPACE"), "corrige");
        raiz.getActionMap().put("corrige", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                corrige();
            }
        });
    }

    private void digitar(String d) {
        controlador.digitarNumero(d);
        atualizarTela();
    }

    private void branco() {
        controlador.votarEmBranco();
        atualizarTela();
    }

    private void corrige() {
        controlador.corrigirNumero();
        atualizarTela();
    }

    private void confirma() {
        if (urna.obterEstado() != EstadoUrna.VOTANDO) {
            return;
        }
        boolean registrou = controlador.confirmarVoto();
        if (registrou) {
            Toolkit.getDefaultToolkit().beep();
            atualizarTela();
        } else {
            lblMensagem.setText("Digite o número completo ou aperte BRANCO.");
        }
    }

    private void novaVotacao() {
        controlador.reiniciar();
        atualizarTela();
    }

    private void mostrarApuracao() {
        StringBuilder sb = new StringBuilder();
        for (Cargo c : Cargo.values()) {
            sb.append(apuracao.obterResultado(c)).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Apuração (simulação)",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void atualizarTela() {
        if (urna.obterEstado() == EstadoUrna.FINALIZADA) {
            cartas.show(areaTela, CARD_FIM);
            return;
        }
        cartas.show(areaTela, CARD_VOTACAO);

        Cargo cargo = urna.obterCargoAtual();
        lblCargo.setText("Seu voto para: " + cargo.getDescricao());
        lblNumero.setText(formatarNumero(controlador.getNumeroDigitado(), cargo.getDigitos()));

        Candidato c = controlador.getCandidatoSelecionado();
        boolean completo = controlador.getNumeroDigitado().length() == cargo.getDigitos();

        if (controlador.isBrancoSelecionado()) {
            lblNumero.setText(" ");
            lblNome.setText("VOTO EM BRANCO");
            lblPartido.setText(" ");
            lblMensagem.setText("CONFIRMA para votar em branco, CORRIGE para voltar.");
        } else if (completo && c != null) {
            lblNome.setText(c.getNome());
            lblPartido.setText(c.getPartido().toString());
            lblMensagem.setText("CONFIRMA para votar, CORRIGE para refazer.");
        } else if (completo) {
            lblNome.setText("NÚMERO ERRADO");
            lblPartido.setText("VOTO NULO");
            lblMensagem.setText("CONFIRMA para votar nulo, CORRIGE para refazer.");
        } else {
            lblNome.setText(" ");
            lblPartido.setText(" ");
            lblMensagem.setText("Digite o número do candidato.");
        }
    }

    private String formatarNumero(String digitado, int total) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < total; i++) {
            sb.append(i < digitado.length() ? digitado.charAt(i) : '_');
            if (i < total - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
