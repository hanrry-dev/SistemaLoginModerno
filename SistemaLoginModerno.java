import java.awt.*;
import java.util.HashMap;
import javax.swing.*;

public class SistemaLoginModerno {

    static HashMap<String, String> usuarios = new HashMap<>();

    public static void main(String[] args) {
        UIManager.put("OptionPane.background", new Color(30, 30, 30));
        UIManager.put("Panel.background", new Color(30, 30, 30));
        UIManager.put("OptionPane.messageForeground", Color.WHITE);

        criarTelaLogin();
    }

    static void criarTelaLogin() {
        JFrame frame = new JFrame("Sistema Login");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("LOGIN");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JTextField email = criarCampo("Email");
        JPasswordField senha = new JPasswordField();
        senha.setMaximumSize(new Dimension(250, 30));
        estilizarCampo(senha);

        JButton btnLogin = criarBotao("Entrar");
        JButton btnCadastro = criarBotao("Cadastrar");
        JButton btnRecuperar = criarBotao("Recuperar Senha");

        panel.add(Box.createVerticalStrut(20));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(20));
        panel.add(email);
        panel.add(Box.createVerticalStrut(10));
        panel.add(senha);
        panel.add(Box.createVerticalStrut(20));
        panel.add(btnLogin);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnCadastro);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnRecuperar);

        frame.add(panel);

        // LOGIN
        btnLogin.addActionListener(e -> {
            if (usuarios.containsKey(email.getText()) &&
                usuarios.get(email.getText()).equals(new String(senha.getPassword()))) {
                JOptionPane.showMessageDialog(frame, "Login realizado!");
            } else {
                JOptionPane.showMessageDialog(frame, "Dados inválidos!");
            }
        });

        // CADASTRO
        btnCadastro.addActionListener(e -> telaCadastro());

        // RECUPERAR
        btnRecuperar.addActionListener(e -> {
            String user = JOptionPane.showInputDialog("Digite seu email:");
            if (usuarios.containsKey(user)) {
                JOptionPane.showMessageDialog(frame, "Senha: " + usuarios.get(user));
            } else {
                JOptionPane.showMessageDialog(frame, "Email não encontrado!");
            }
        });

        frame.setVisible(true);
    }

    static void telaCadastro() {
        JFrame frame = new JFrame("Cadastro");
        frame.setSize(350, 250);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField email = criarCampo("Novo Email");
        JPasswordField senha = new JPasswordField();
        senha.setMaximumSize(new Dimension(250, 30));
        estilizarCampo(senha);

        JButton salvar = criarBotao("Salvar");

        panel.add(Box.createVerticalStrut(20));
        panel.add(email);
        panel.add(Box.createVerticalStrut(10));
        panel.add(senha);
        panel.add(Box.createVerticalStrut(20));
        panel.add(salvar);

        frame.add(panel);

        salvar.addActionListener(e -> {
            if (usuarios.containsKey(email.getText())) {
                JOptionPane.showMessageDialog(frame, "Já existe!");
            } else {
                usuarios.put(email.getText(), new String(senha.getPassword()));
                JOptionPane.showMessageDialog(frame, "Cadastrado!");
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }

    // COMPONENTES ESTILIZADOS

    static JTextField criarCampo(String texto) {
        JTextField campo = new JTextField(texto);
        campo.setMaximumSize(new Dimension(250, 30));
        estilizarCampo(campo);
        return campo;
    }

    static void estilizarCampo(JTextField campo) {
        campo.setBackground(new Color(50, 50, 50));
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(Color.WHITE);
        campo.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    static JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setBackground(new Color(70, 130, 180));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return botao;
    }
}