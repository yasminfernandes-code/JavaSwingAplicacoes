import javax.swing.ButtonGroup;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App {
    public static void main(String[] args){
        JFrame frame = new JFrame("Escolha seus cursos");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

      
        JRadioButton curso1 = new JRadioButton("Curso 1");
        JRadioButton curso2 = new JRadioButton("Curso 2");
        JRadioButton curso3 = new JRadioButton("Curso 3");

        
        ButtonGroup grupoCursos = new ButtonGroup();
        grupoCursos.add(curso1);
        grupoCursos.add(curso2);
        grupoCursos.add(curso3);

        
        JButton botaoConfirmar = new JButton("Confirmar");

        
        botaoConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cursoSelecionado = "";

                if (curso1.isSelected()) {
                    cursoSelecionado = "Curso 1";
                } else if (curso2.isSelected()) {
                    cursoSelecionado = "Curso 2";
                } else if (curso3.isSelected()) {
                    cursoSelecionado = "Curso 3";
                } else {
                    cursoSelecionado = "Nenhum curso selecionado.";
                }

                JOptionPane.showMessageDialog(frame, "Curso selecionado: " + cursoSelecionado);
            }
        });


        frame.add(curso1);
        frame.add(curso2);
        frame.add(curso3);
        frame.add(botaoConfirmar);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
