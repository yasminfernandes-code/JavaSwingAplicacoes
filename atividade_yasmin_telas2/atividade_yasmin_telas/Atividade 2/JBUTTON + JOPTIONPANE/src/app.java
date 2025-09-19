import javax.swing.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        // Cria a janela
        JFrame janela = new JFrame("Atividade 2 - Botão com Mensagem");
        janela.setSize(300, 150);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null); // Centraliza a janela

        // Cria o botão
        JButton botao = new JButton("Clique aqui");

        // Ação do botão
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Botão clicado!");
            }
        });

        // Adiciona o botão na janela
        janela.add(botao);

        // Deixa a janela visível
        janela.setVisible(true);
    }
}
