import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App {
    public static void main(String[] args){
        // Cria o frame principal
        JFrame frame = new JFrame("Escolha seus hobbies");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout()); // Para organizar os componentes em linha

        // Cria os JCheckBox
        JCheckBox check1 = new JCheckBox("Ler");
        JCheckBox check2 = new JCheckBox("Esportes");
        JCheckBox check3 = new JCheckBox("Música");

        // Cria o botão
        JButton botao = new JButton("Mostrar Seleção");

        // Adiciona os componentes no frame
        frame.add(check1);
        frame.add(check2);
        frame.add(check3);
        frame.add(botao);

        // Adiciona o evento ao botão
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder selecionados = new StringBuilder("Hobbies selecionados:\n");

                if (check1.isSelected()) {
                    selecionados.append("- Ler\n");
                }
                if (check2.isSelected()) {
                    selecionados.append("- Esportes\n");
                }
                if (check3.isSelected()) {
                    selecionados.append("- Música\n");
                }

                // Caso nenhum esteja selecionado
                if (selecionados.toString().equals("Hobbies selecionados:\n")) {
                    selecionados.append("Nenhum hobby selecionado.");
                }

                // Mostra o JOptionPane com os hobbies selecionados
                JOptionPane.showMessageDialog(frame, selecionados.toString());
            }
        });

        frame.setLocationRelativeTo(null); // Centraliza a janela
        frame.setVisible(true);
    }
}
