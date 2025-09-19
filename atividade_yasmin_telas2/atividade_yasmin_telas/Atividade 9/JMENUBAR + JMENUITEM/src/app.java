import javax.swing.*;

public class App {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Atividade 9 - Menu de Aplicação");
        janela.setSize(400, 200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem novo = new JMenuItem("Novo");
        JMenuItem abrir = new JMenuItem("Abrir");
        JMenuItem sair = new JMenuItem("Sair");
        sair.addActionListener(e -> System.exit(0));

        menuArquivo.add(novo);
        menuArquivo.add(abrir);
        menuArquivo.addSeparator();
        menuArquivo.add(sair);

        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem sobre = new JMenuItem("Sobre");
        sobre.addActionListener(e ->
                JOptionPane.showMessageDialog(janela,
                        "Sistema de Menu - Exemplo\nVersão 1.0",
                        "Sobre", JOptionPane.INFORMATION_MESSAGE));
        menuAjuda.add(sobre);

        menuBar.add(menuArquivo);
        menuBar.add(menuAjuda);

        janela.setJMenuBar(menuBar);
        janela.setVisible(true);
    }
}
