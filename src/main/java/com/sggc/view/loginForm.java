
package com.sggc.view;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Tela responsável pelo login do sistema
public class loginForm extends JFrame {

    private static final Logger logger =
            Logger.getLogger(loginForm.class.getName());

    private JPanel jfundo;
    private JTextField txtEmail;
    private JPasswordField txtSenha;
    private JButton btnEntrar;

    private JLabel jSubtitulo;
    private JLabel jSGGC;
    private JLabel jSenha;
    private JLabel jEmail;

    // Construtor da tela
    public loginForm() {
        initComponents();

        setTitle("Login - SGGC");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1920, 1080);
        setMinimumSize(new Dimension(1400, 850));
        setLocationRelativeTo(null);
        setResizable(true);
    }

    // Inicializa os componentes
    private void initComponents() {

        // Painel principal
        jfundo = new JPanel(new BorderLayout());
        jfundo.setBackground(Color.WHITE);

        // Título centralizado na parte superior
        JPanel painelTitulo = new JPanel();
        painelTitulo.setLayout(new BoxLayout(painelTitulo, BoxLayout.Y_AXIS));
        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.setBorder(
                BorderFactory.createEmptyBorder(45, 30, 30, 30)
        );

        jSGGC = new JLabel("SGGC");
        jSGGC.setFont(new Font("Segoe UI", Font.BOLD, 46));
        jSGGC.setForeground(Color.BLACK);
        jSGGC.setAlignmentX(Component.CENTER_ALIGNMENT);

        jSubtitulo = new JLabel(
                "Sistema de Gestão de Gastos Condominiais"
        );
        jSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        jSubtitulo.setForeground(Color.BLACK);
        jSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        painelTitulo.add(jSGGC);
        painelTitulo.add(Box.createVerticalStrut(8));
        painelTitulo.add(jSubtitulo);

        jfundo.add(painelTitulo, BorderLayout.NORTH);

        // Painel que posiciona o formulário à direita
        JPanel painelCentro = new JPanel(new GridBagLayout());
        painelCentro.setBackground(Color.WHITE);

        // Formulário de login
        JPanel painelLogin = new JPanel();
        painelLogin.setLayout(new BoxLayout(painelLogin, BoxLayout.Y_AXIS));
        painelLogin.setBackground(Color.WHITE);
        painelLogin.setBorder(
                BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );
        painelLogin.setPreferredSize(new Dimension(430, 480));

        // Título do formulário
        JLabel lblTituloLogin = new JLabel("Bem-vindo!");
        lblTituloLogin.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTituloLogin.setForeground(Color.BLACK);
        lblTituloLogin.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Descrição
        JLabel lblDescricao = new JLabel(
                "Entre com seus dados para continuar."
        );
        lblDescricao.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblDescricao.setForeground(new Color(110, 110, 110));
        lblDescricao.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Campo de e-mail
        jEmail = new JLabel("E-mail");
        configurarLabel(jEmail);

        txtEmail = new JTextField();
        configurarCampo(txtEmail);

        // Campo de senha
        jSenha = new JLabel("Senha");
        configurarLabel(jSenha);

        txtSenha = new JPasswordField();
        configurarCampo(txtSenha);

        // Botão entrar
        btnEntrar = new JButton("Entrar");
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnEntrar.setBackground(Color.BLACK);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEntrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnEntrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnEntrar.setPreferredSize(new Dimension(350, 48));

        btnEntrar.addActionListener(this::btnEntrarActionPerformed);

        // Montagem do formulário
        painelLogin.add(lblTituloLogin);
        painelLogin.add(Box.createVerticalStrut(8));
        painelLogin.add(lblDescricao);

        painelLogin.add(Box.createVerticalStrut(45));

        painelLogin.add(jEmail);
        painelLogin.add(Box.createVerticalStrut(10));
        painelLogin.add(txtEmail);

        painelLogin.add(Box.createVerticalStrut(25));

        painelLogin.add(jSenha);
        painelLogin.add(Box.createVerticalStrut(10));
        painelLogin.add(txtSenha);

        painelLogin.add(Box.createVerticalStrut(35));

        painelLogin.add(btnEntrar);

        // Posiciona o formulário na direita
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(0, 0, 0, 160);

        painelCentro.add(painelLogin, gbc);

        jfundo.add(painelCentro, BorderLayout.CENTER);

        setContentPane(jfundo);

        // Permite entrar pressionando Enter
        getRootPane().setDefaultButton(btnEntrar);
    }

    // Configura os rótulos
    private void configurarLabel(JLabel label) {

        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(Color.BLACK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Configura os campos de texto
    private void configurarCampo(JTextField campo) {

        campo.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        campo.setForeground(Color.BLACK);
        campo.setBackground(Color.WHITE);
        campo.setCaretColor(Color.BLACK);

        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 190, 190)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        campo.setPreferredSize(new Dimension(350, 48));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Realiza a validação do login
    private void btnEntrarActionPerformed(java.awt.event.ActionEvent evt) {

        String email = txtEmail.getText().trim();
        String senha = new String(txtSenha.getPassword());

        if (email.isEmpty() || senha.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos!"
            );

            return;
        }

        // Recupera as credenciais administrativas das variáveis de ambiente
        String emailAdmin = System.getenv("SGGC_ADMIN_EMAIL");
        String senhaAdmin = System.getenv("SGGC_ADMIN_PASSWORD");

        // Verifica se as credenciais foram configuradas
        if (emailAdmin == null || senhaAdmin == null
                || emailAdmin.isBlank() || senhaAdmin.isBlank()) {

            JOptionPane.showMessageDialog(
                    this,
                    "As credenciais administrativas não foram configuradas."
            );

            return;
        }

        // Valida o acesso do administrador
        if (email.equals(emailAdmin) && senha.equals(senhaAdmin)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login realizado com sucesso!"
            );

            mainScreen dashboard = new mainScreen();
            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Email ou senha inválidos!"
            );
        }
    }

    // Inicializa o sistema
    public static void main(String[] args) {

        try {
            for (UIManager.LookAndFeelInfo info :
                    UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }

        } catch (ReflectiveOperationException |
                 UnsupportedLookAndFeelException ex) {

            logger.log(Level.SEVERE, null, ex);
        }

        EventQueue.invokeLater(() ->
                new loginForm().setVisible(true)
        );
    }
}
