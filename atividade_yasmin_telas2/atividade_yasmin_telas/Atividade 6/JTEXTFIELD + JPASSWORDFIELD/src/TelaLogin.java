/*6. ATIVIDADE 6 – FORMULÁRIO DE LOGIN (JTEXTFIELD + JPASSWORDFIELD)
Monte uma tela de login com:
- Campo usuário (JTextField);
- Campo senha (JPasswordField);
- Botão “Entrar” que verifica:
- Usuário = “admin” e senha = “1234” → mostra mensagem “Login realizado com sucesso”;
- Caso contrário → mostra “Usuário ou senha incorretos”.*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TelaLogin extends JFrame {

    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JButton botaoEntrar;

    public TelaLogin() {
        // Configurações da janela
        setTitle("Tela de Login");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza a tela

        // Painel principal
        JPanel painel = new JPanel(new GridLayout(3, 2, 5, 5));

        // Componentes
        JLabel labelUsuario = new JLabel("Usuário:");
        campoUsuario = new JTextField();

        JLabel labelSenha = new JLabel("Senha:");
        campoSenha = new JPasswordField();

        botaoEntrar = new JButton("Entrar");

        // Ação do botão
        botaoEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = campoUsuario.getText();
                String senha = new String(campoSenha.getPassword());

                if (usuario.equals("admin") && senha.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Usuário ou senha incorreto!");
                }
            }
        });

        // Adiciona os componentes no painel
        painel.add(labelUsuario);
        painel.add(campoUsuario);
        painel.add(labelSenha);
        painel.add(campoSenha);
        painel.add(new JLabel()); // espaço vazio
        painel.add(botaoEntrar);

        // Adiciona painel na janela
        add(painel);
    }

    public static void main(String[] args) {
        // Executa a aplicação
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TelaLogin().setVisible(true);
            }
        });
    }
}
