/*3. ATIVIDADE 3 – ENTRADA DE NOME (JTEXTFIELD + JBUTTON + JLABEL)
Crie uma janela com:
- Um JTextField para digitar o nome;
- Um JButton “Confirmar”;
- Um JLabel que mostra o texto “Olá, [nome digitado]!” após clicar no botão. */

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exemplo JTextField");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Define o layout do frame
        frame.setLayout(new FlowLayout());

        JTextField campoTexto = new JTextField(20);
        String nome = campoTexto.getText();

        JButton botao = new JButton("Confirmar");

        JLabel mostrarnome = new JLabel("oi, " + nome);

        
        frame.add(campoTexto);
        frame.add(botao);
        frame.add(mostrarnome);
       

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
