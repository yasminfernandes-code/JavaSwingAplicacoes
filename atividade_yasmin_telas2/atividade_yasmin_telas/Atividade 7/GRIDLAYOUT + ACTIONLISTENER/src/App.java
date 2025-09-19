import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Atividade 7 - Calculadora Básica");
        janela.setSize(300, 150);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setLayout(new GridLayout(3, 2, 5, 5));

        JTextField campo1 = new JTextField();
        JTextField campo2 = new JTextField();
        JLabel resultado = new JLabel("Resultado: ");
        JButton btnSomar = new JButton("Somar");
        JButton btnSubtrair = new JButton("Subtrair");

        janela.add(new JLabel("Número 1:"));
        janela.add(campo1);
        janela.add(new JLabel("Número 2:"));
        janela.add(campo2);
        janela.add(btnSomar);
        janela.add(btnSubtrair);
        janela.add(resultado);

        btnSomar.addActionListener(e -> {
            double n1 = Double.parseDouble(campo1.getText());
            double n2 = Double.parseDouble(campo2.getText());
            resultado.setText("Resultado: " + (n1 + n2));
        });

        btnSubtrair.addActionListener(e -> {
            double n1 = Double.parseDouble(campo1.getText());
            double n2 = Double.parseDouble(campo2.getText());
            resultado.setText("Resultado: " + (n1 - n2));
        });

        janela.setVisible(true);
    }
}
