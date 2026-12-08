
package com.sggc.view;

import javax.swing.*;
import java.awt.*;

// Tela principal do sistema
public class mainScreen extends JFrame {

    private final Color preto = new Color(25, 25, 25);
    private final Color cinzaEscuro = new Color(65, 65, 65);
    private final Color fundo = new Color(245, 245, 245);
    private final Color branco = Color.WHITE;

    // Gerenciador das telas
    private CardLayout cardLayout;
    private JPanel painelCards;

    // Identificadores das telas
    private static final String DASHBOARD = "dashboard";
    private static final String CASAS = "casas";
    private static final String DESPESAS = "despesas";
    private static final String PAGAMENTOS = "pagamentos";

    // Construtor da tela principal
    public mainScreen() {

        initComponents();

        setTitle("SGGC - Sistema de Gestão de Gastos Condominiais");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        setSize(1920, 1080);
        setMinimumSize(new Dimension(1400, 850));

        setLocationRelativeTo(null);
        setResizable(true);
    }

    // Inicialização da janela
    private void initComponents() {

        JPanel painelPrincipal = new JPanel(new BorderLayout(0, 0));
        painelPrincipal.setBackground(fundo);

        // Cria o gerenciador de cartões
        cardLayout = new CardLayout();

        // Painel que armazenará todas as telas
        painelCards = new JPanel(cardLayout);
        painelCards.setBackground(fundo);

        // Adiciona o Dashboard
        painelCards.add(criarDashboard(), DASHBOARD);

        // Adiciona as telas reais
        painelCards.add(new casaForm(), CASAS);
        painelCards.add(new despesaForm(), DESPESAS);
        painelCards.add(new pagamentoForm(), PAGAMENTOS);

        // Menu lateral
        JPanel menu = criarMenu();

        painelPrincipal.add(menu, BorderLayout.WEST);
        painelPrincipal.add(painelCards, BorderLayout.CENTER);

        setContentPane(painelPrincipal);

        // Abre inicialmente o Dashboard
        mostrarTela(DASHBOARD);
    }

    // Menu lateral
    private JPanel criarMenu() {

        JPanel menu = new JPanel();

        menu.setBackground(preto);
        menu.setPreferredSize(new Dimension(250, 0));
        menu.setMinimumSize(new Dimension(250, 0));

        menu.setBorder(
                BorderFactory.createEmptyBorder(35, 20, 30, 20)
        );

        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("SGGC");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 38));
        titulo.setForeground(branco);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo1 = new JLabel("Sistema de Gestão de");
        JLabel subtitulo2 = new JLabel("Gastos Condominiais");

        subtitulo1.setForeground(new Color(190, 190, 190));
        subtitulo2.setForeground(new Color(190, 190, 190));

        subtitulo1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo2.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        subtitulo1.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo2.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(titulo);
        menu.add(Box.createVerticalStrut(12));
        menu.add(subtitulo1);
        menu.add(subtitulo2);

        menu.add(Box.createVerticalStrut(90));

        // Botões de navegação
        JButton btnDashboard = criarBotaoMenu("Inicio");
        JButton btnCasas = criarBotaoMenu("Casas");
        JButton btnDespesas = criarBotaoMenu("Despesas");
        JButton btnPagamentos = criarBotaoMenu("Pagamentos");

        btnDashboard.addActionListener(e -> mostrarTela(DASHBOARD));
        btnCasas.addActionListener(e -> mostrarTela(CASAS));
        btnDespesas.addActionListener(e -> mostrarTela(DESPESAS));
        btnPagamentos.addActionListener(e -> mostrarTela(PAGAMENTOS));

        menu.add(btnDashboard);
        menu.add(Box.createVerticalStrut(18));

        menu.add(btnCasas);
        menu.add(Box.createVerticalStrut(18));

        menu.add(btnDespesas);
        menu.add(Box.createVerticalStrut(18));

        menu.add(btnPagamentos);

        // Mantém o botão Sair na parte inferior
        menu.add(Box.createVerticalGlue());

        JButton btnSair = criarBotaoMenu("Sair");

        btnSair.addActionListener(e -> btnSairActionPerformed());

        menu.add(btnSair);

        return menu;
    }

    // Estilo dos botões do menu
    private JButton criarBotaoMenu(String texto) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        botao.setForeground(branco);
        botao.setBackground(new Color(45, 45, 45));

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.setAlignmentX(Component.CENTER_ALIGNMENT);

        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        botao.setPreferredSize(new Dimension(210, 48));
        botao.setMinimumSize(new Dimension(210, 48));

        return botao;
    }

    // Troca o conteúdo central
    private void mostrarTela(String nomeTela) {

        cardLayout.show(painelCards, nomeTela);
    }

    // Dashboard
    private JPanel criarDashboard() {

        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(fundo);

        painel.setBorder(
                BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );

        JPanel areaCentral = new JPanel(new GridBagLayout());
        areaCentral.setBackground(branco);

        areaCentral.setBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 225, 225)
                )
        );

        JPanel mensagem = new JPanel();

        mensagem.setOpaque(false);

        mensagem.setLayout(
                new BoxLayout(mensagem, BoxLayout.Y_AXIS)
        );

        JLabel titulo = new JLabel("Bem-vindo ao SGGC");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        titulo.setForeground(preto);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descricao = new JLabel(
                "Sistema de Gestão de Gastos Condominiais"
        );

        descricao.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        descricao.setForeground(cinzaEscuro);
        descricao.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel orientacao = new JLabel(
                "Selecione uma opção no menu lateral para começar."
        );

        orientacao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        orientacao.setForeground(cinzaEscuro);
        orientacao.setAlignmentX(Component.CENTER_ALIGNMENT);

        mensagem.add(titulo);
        mensagem.add(Box.createVerticalStrut(15));
        mensagem.add(descricao);
        mensagem.add(Box.createVerticalStrut(25));
        mensagem.add(orientacao);

        areaCentral.add(mensagem);

        painel.add(areaCentral, BorderLayout.CENTER);

        return painel;
    }

    // Realizar logout
    private void btnSairActionPerformed() {

        new loginForm().setVisible(true);
        dispose();
    }

    // Inicializa a aplicação
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new mainScreen().setVisible(true)
        );
    }
}
