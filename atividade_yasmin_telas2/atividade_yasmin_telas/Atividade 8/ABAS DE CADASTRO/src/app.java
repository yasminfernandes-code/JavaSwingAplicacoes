import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Atividade 8 - Cadastro com Abas");
        janela.setSize(400, 250);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();

        JTextField txtNome = new JTextField();
        JTextField txtIdade = new JTextField();
        JTextField txtRua = new JTextField();
        JTextField txtCidade = new JTextField();
        JTextArea resumo = new JTextArea();
        resumo.setEditable(false);

        JPanel painel1 = new JPanel(new GridLayout(2, 2));
        painel1.add(new JLabel("Nome:"));
        painel1.add(txtNome);
        painel1.add(new JLabel("Idade:"));
        painel1.add(txtIdade);

        JPanel painel2 = new JPanel(new GridLayout(2, 2));
        painel2.add(new JLabel("Rua:"));
        painel2.add(txtRua);
        painel2.add(new JLabel("Cidade:"));
        painel2.add(txtCidade);

        JPanel painel3 = new JPanel(new BorderLayout());
        JButton btnAtualizar = new JButton("Atualizar Resumo");
        painel3.add(new JScrollPane(resumo), BorderLayout.CENTER);
        painel3.add(btnAtualizar, BorderLayout.SOUTH);

        btnAtualizar.addActionListener(e -> {
            resumo.setText("Nome: " + txtNome.getText() + "\n");
            resumo.append("Idade: " + txtIdade.getText() + "\n");
            resumo.append("Rua: " + txtRua.getText() + "\n");
            resumo.append("Cidade: " + txtCidade.getText() + "\n");
        });

        abas.add("Dados Pessoais", painel1);
        abas.add("Endereço", painel2);
        abas.add("Resumo", painel3);

        janela.add(abas);
        janela.setVisible(true);
    }
}
