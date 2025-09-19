/*. ATIVIDADE 1 – PRIMEIRA JANELA (JFRAME + JLABEL)
Crie uma janela (JFrame) com título “Bem-vindo ao Swing” que exiba um JLabel com a frase “Olá,
mundo gráfico!”.s8 */
import javax.swing.JFrame;
import javax.swing.JLabel;

public class App {
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("Bem-vindo ao Swing");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        

            
        JLabel label = new JLabel("Olá, mundo gráfico!", JLabel.CENTER); // centraliza o texto
        frame.add(label);
        frame.setVisible(true);
    }
}
