import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Atividade 10 - Barra de Progresso");
        janela.setSize(300, 120);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setLayout(new BorderLayout());

        JProgressBar barra = new JProgressBar(0, 100);
        barra.setStringPainted(true);
        JButton btnCarregar = new JButton("Carregar");

        janela.add(barra, BorderLayout.CENTER);
        janela.add(btnCarregar, BorderLayout.SOUTH);

        btnCarregar.addActionListener(e -> {
            new Thread(() -> {
                for (int i = 0; i <= 100; i++) {
                    barra.setValue(i);
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
                JOptionPane.showMessageDialog(janela, "Processo concluído!");
            }).start();
        });

        janela.setVisible(true);
    }
}
