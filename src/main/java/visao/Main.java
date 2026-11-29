package visao;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Main {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Urna Cidadã");
        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.add(new JLabel("Urna Cidadã funcionando", SwingConstants.CENTER));
        janela.setVisible(true);
    }
}