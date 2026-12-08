
package com.sggc.view;

import com.sggc.model.casa;
import com.sggc.model.usuario;
import com.sggc.service.casaService;
import com.sggc.service.usuarioService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

// Painel responsável pelo cadastro de casas e moradores
public class casaForm extends JPanel {

    private final casaService casaService = new casaService();
    private final usuarioService usuarioService = new usuarioService();

    private int idCasaEditando = 0;
    private int idMoradorEditando = 0;

    private JTextField txtNumero;
    private JTextField txtBloco;
    private JTextField txtNome;
    private JTextField txtCelular;
    private JTextField txtEmail;

    private JComboBox<String> cbStatus;
    private JComboBox<casa> cbCasa;

    private JTable tabelaCasas;
    private JTable tabelaMoradores;

    private DefaultTableModel modeloCasas;
    private DefaultTableModel modeloMoradores;

    private final Color preto = new Color(25, 25, 25);
    private final Color cinzaEscuro = new Color(65, 65, 65);
    private final Color cinza = new Color(235, 235, 235);
    private final Color fundo = new Color(245, 245, 245);
    private final Color branco = Color.WHITE;

    // CONSTRUTOR
    public casaForm() {

        initComponents();
        carregarDados();
    }

    // INICIALIZA OS COMPONENTES
    private void initComponents() {

        setLayout(new BorderLayout(0, 0));
        setBackground(fundo);

        JPanel cadastro = criarCadastro();
        JPanel tabelas = criarTabelas();

        // As tabelas ocupam o centro
        add(tabelas, BorderLayout.CENTER);

        // O cadastro fica à direita
        add(cadastro, BorderLayout.EAST);
    }

    // ÁREA DE CADASTRO
    private JPanel criarCadastro() {

        JPanel painel = new JPanel();
        painel.setBackground(branco);
        painel.setPreferredSize(new Dimension(430, 0));

        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 1, 0, 0, cinza),
                BorderFactory.createEmptyBorder(35, 30, 30, 30)
        ));

        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel tituloCasa = criarTitulo("Cadastro de Casas");

        txtNumero = criarCampoTexto();
        txtBloco = criarCampoTexto();

        cbStatus = new JComboBox<>(new String[]{"Ativo", "Inativo"});
        estilizarCombo(cbStatus);

        JButton btnSalvar = criarBotao("Salvar Casa", true);
        JButton btnLimpar = criarBotao("Limpar Campos", false);

        btnSalvar.addActionListener(this::btnSalvarActionPerformed);
        btnLimpar.addActionListener(e -> limparCampos());

        painel.add(tituloCasa);
        painel.add(Box.createVerticalStrut(35));

        adicionarCampo(painel, "Número", txtNumero);
        adicionarCampo(painel, "Bloco", txtBloco);
        adicionarCampo(painel, "Status", cbStatus);

        painel.add(Box.createVerticalStrut(12));
        painel.add(btnSalvar);

        painel.add(Box.createVerticalStrut(45));
        painel.add(criarSeparador());
        painel.add(Box.createVerticalStrut(35));

        JLabel tituloMorador = criarTitulo("Cadastro de Morador");

        txtNome = criarCampoTexto();
        txtCelular = criarCampoTexto();
        txtEmail = criarCampoTexto();

        cbCasa = new JComboBox<>();
        estilizarCombo(cbCasa);

        JButton btnSalvarMorador = criarBotao("Salvar Morador", true);

        btnSalvarMorador.addActionListener(this::btnSalvarMActionPerformed);

        painel.add(tituloMorador);
        painel.add(Box.createVerticalStrut(35));

        adicionarCampo(painel, "Nome", txtNome);
        adicionarCampo(painel, "Celular", txtCelular);
        adicionarCampo(painel, "Email", txtEmail);
        adicionarCampo(painel, "Casa", cbCasa);

        painel.add(Box.createVerticalStrut(12));
        painel.add(btnSalvarMorador);
        painel.add(Box.createVerticalStrut(18));
        painel.add(btnLimpar);

        return painel;
    }

    // CRIA OS TÍTULOS DOS FORMULÁRIOS
    private JLabel criarTitulo(String texto) {

        JLabel titulo = new JLabel(texto);

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titulo.setForeground(preto);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        return titulo;
    }

    // CRIA OS CAMPOS DE TEXTO
    private JTextField criarCampoTexto() {

        JTextField campo = new JTextField();

        campo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        campo.setForeground(preto);
        campo.setBackground(branco);
        campo.setCaretColor(preto);

        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(7, 12, 7, 12)
        ));

        campo.setPreferredSize(new Dimension(350, 44));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        return campo;
    }

    // CONFIGURA AS CAIXAS DE SELEÇÃO
    private void estilizarCombo(JComboBox<?> combo) {

        combo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        combo.setForeground(preto);
        combo.setBackground(branco);

        combo.setBorder(BorderFactory.createLineBorder(
                new Color(210, 210, 210)
        ));

        combo.setPreferredSize(new Dimension(350, 44));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
    }

    // ADICIONA UM CAMPO COM SEU RÓTULO
    private void adicionarCampo(
            JPanel painel,
            String texto,
            JComponent campo
    ) {

        JLabel label = new JLabel(texto);

        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(cinzaEscuro);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        painel.add(label);
        painel.add(Box.createVerticalStrut(9));
        painel.add(campo);
        painel.add(Box.createVerticalStrut(20));
    }

    // CRIA OS BOTÕES DOS FORMULÁRIOS
    private JButton criarBotao(String texto, boolean principal) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.LEFT_ALIGNMENT);

        if (principal) {
            botao.setBackground(preto);
            botao.setForeground(branco);
        } else {
            botao.setBackground(cinza);
            botao.setForeground(preto);
        }

        botao.setPreferredSize(new Dimension(350, 46));
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));

        return botao;
    }

    // CRIA O SEPARADOR DOS FORMULÁRIOS
    private JSeparator criarSeparador() {

        JSeparator separador = new JSeparator();

        separador.setForeground(cinza);
        separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        return separador;
    }

    // ÁREA DAS TABELAS
    private JPanel criarTabelas() {

        JPanel painel = new JPanel(new BorderLayout(15, 25));
        painel.setBackground(fundo);

        painel.setBorder(
                BorderFactory.createEmptyBorder(35, 35, 30, 35)
        );

        JLabel titulo = new JLabel("Gerenciamento de Casas e Moradores");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titulo.setForeground(preto);

        JLabel descricao = new JLabel(
                "Consulte, cadastre, edite e remova os registros."
        );

        descricao.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        descricao.setForeground(cinzaEscuro);

        JPanel cabecalho = new JPanel();
        cabecalho.setOpaque(false);
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));

        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(10));
        cabecalho.add(descricao);

        // MODELO DA TABELA DE CASAS
        modeloCasas = new DefaultTableModel(
                new String[]{"ID", "Número", "Bloco", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // MODELO DA TABELA DE MORADORES
        modeloMoradores = new DefaultTableModel(
                new String[]{"ID", "Nome", "Email", "Celular", "Casa"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaCasas = new JTable(modeloCasas);
        tabelaMoradores = new JTable(modeloMoradores);

        estilizarTabela(tabelaCasas);
        estilizarTabela(tabelaMoradores);

        tabelaCasas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaMoradores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // IMPEDE A SELEÇÃO SIMULTÂNEA DAS DUAS TABELAS
        tabelaCasas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && tabelaCasas.getSelectedRow() >= 0) {
                tabelaMoradores.clearSelection();
            }
        });

        tabelaMoradores.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && tabelaMoradores.getSelectedRow() >= 0) {
                tabelaCasas.clearSelection();
            }
        });

        JPanel painelTabelaCasas = criarPainelTabela(
                "Casas cadastradas",
                tabelaCasas
        );

        JPanel painelTabelaMoradores = criarPainelTabela(
                "Moradores cadastrados",
                tabelaMoradores
        );

        JPanel conteudo = new JPanel(new GridLayout(2, 1, 0, 25));
        conteudo.setOpaque(false);

        conteudo.add(painelTabelaCasas);
        conteudo.add(painelTabelaMoradores);

        // BOTÕES DE AÇÃO DAS TABELAS
        JButton btnExcluir = criarBotao("Excluir", false);
        JButton btnEditarCasa = criarBotao("Editar Casa", false);
        JButton btnEditarMorador = criarBotao("Editar Morador", true);

        btnExcluir.setPreferredSize(new Dimension(140, 44));
        btnEditarCasa.setPreferredSize(new Dimension(160, 44));
        btnEditarMorador.setPreferredSize(new Dimension(180, 44));

        btnExcluir.addActionListener(this::btnExcluirActionPerformed);
        btnEditarCasa.addActionListener(this::btnEditarCasaActionPerformed);
        btnEditarMorador.addActionListener(this::btnEditarmoradorActionPerformed);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 8));
        botoes.setOpaque(false);

        botoes.add(btnExcluir);
        botoes.add(btnEditarCasa);
        botoes.add(btnEditarMorador);

        painel.add(cabecalho, BorderLayout.NORTH);
        painel.add(conteudo, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }

    // CRIA O PAINEL INDIVIDUAL DE CADA TABELA
    private JPanel criarPainelTabela(String titulo, JTable tabela) {

        JPanel painel = new JPanel(new BorderLayout(8, 15));
        painel.setBackground(branco);

        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 225, 225)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel label = new JLabel(titulo);
        label.setFont(new Font("Segoe UI", Font.BOLD, 17));
        label.setForeground(preto);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(branco);

        painel.add(label, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);

        return painel;
    }

    // PADRONIZAÇÃO VISUAL DAS TABELAS
    private void estilizarTabela(JTable tabela) {

        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabela.setForeground(preto);
        tabela.setBackground(branco);

        tabela.setRowHeight(38);
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);
        tabela.setGridColor(new Color(235, 235, 235));

        tabela.setSelectionBackground(new Color(225, 225, 225));
        tabela.setSelectionForeground(preto);

        tabela.setFillsViewportHeight(true);
        tabela.setIntercellSpacing(new Dimension(0, 1));

        // CABEÇALHO
        JTableHeader cabecalho = tabela.getTableHeader();

        cabecalho.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cabecalho.setForeground(branco);
        cabecalho.setBackground(preto);
        cabecalho.setOpaque(true);
        cabecalho.setPreferredSize(new Dimension(0, 44));
        cabecalho.setReorderingAllowed(false);

        // RENDERIZADOR PERSONALIZADO DO CABEÇALHO
        DefaultTableCellRenderer renderizadorCabecalho =
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable tabela,
                            Object valor,
                            boolean selecionado,
                            boolean foco,
                            int linha,
                            int coluna
                    ) {

                        JLabel label = (JLabel) super.getTableCellRendererComponent(
                                tabela,
                                valor,
                                selecionado,
                                foco,
                                linha,
                                coluna
                        );

                        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
                        label.setForeground(branco);
                        label.setBackground(preto);
                        label.setHorizontalAlignment(SwingConstants.LEFT);
                        label.setOpaque(true);

                        label.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createMatteBorder(
                                        0, 0, 1, 1,
                                        new Color(85, 85, 85)
                                ),
                                BorderFactory.createEmptyBorder(0, 12, 0, 6)
                        ));

                        return label;
                    }
                };

        cabecalho.setDefaultRenderer(renderizadorCabecalho);
    }

    // CARREGAR DADOS DO BANCO
    private void carregarDados() {

        listarCasas();
        listarMoradores();
        atualizarComboCasas();
    }

    // LISTA AS CASAS CADASTRADAS
    public void listarCasas() {

        modeloCasas.setRowCount(0);

        List<casa> lista = casaService.listar();

        for (casa c : lista) {

            modeloCasas.addRow(new Object[]{
                    c.getId(),
                    c.getNumero(),
                    c.getBloco(),
                    c.getStatus()
            });
        }
    }

    // LISTA OS MORADORES CADASTRADOS
    public void listarMoradores() {

        modeloMoradores.setRowCount(0);

        List<usuario> lista = usuarioService.listar();

        for (usuario u : lista) {

            if ("Morador".equals(u.getTipo())) {

                modeloMoradores.addRow(new Object[]{
                        u.getId(),
                        u.getNome(),
                        u.getEmail(),
                        u.getCelular(),
                        u.getCasa() != null
                                ? u.getCasa().getNumero()
                                : "Sem casa"
                });
            }
        }
    }

    // ATUALIZA AS OPÇÕES DE CASAS NO FORMULÁRIO
    private void atualizarComboCasas() {

        cbCasa.removeAllItems();

        List<casa> lista = casaService.listar();

        for (casa c : lista) {
            cbCasa.addItem(c);
        }
    }

    // LIMPAR CAMPOS
    private void limparCampos() {

        txtNumero.setText("");
        txtBloco.setText("");
        txtNome.setText("");
        txtCelular.setText("");
        txtEmail.setText("");

        cbStatus.setSelectedIndex(0);

        if (cbCasa.getItemCount() > 0) {
            cbCasa.setSelectedIndex(0);
        }

        idCasaEditando = 0;
        idMoradorEditando = 0;
    }

    // SALVAR OU ATUALIZAR CASA
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {

        if (txtNumero.getText().trim().isEmpty()
                || txtBloco.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        try {

            casa c = new casa();

            c.setNumero(Integer.parseInt(txtNumero.getText().trim()));
            c.setBloco(txtBloco.getText().trim());
            c.setStatus(cbStatus.getSelectedItem().toString());

            if (idCasaEditando == 0) {

                casaService.salvar(c);

                JOptionPane.showMessageDialog(this,
                        "Casa cadastrada com sucesso!");

            } else {

                c.setId(idCasaEditando);
                casaService.atualizar(c);

                JOptionPane.showMessageDialog(this,
                        "Casa atualizada com sucesso!");
            }

            listarCasas();
            atualizarComboCasas();
            limparCampos();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Número inválido!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar casa:\n" + e.getMessage());
        }
    }

    // SALVAR OU ATUALIZAR MORADOR
    private void btnSalvarMActionPerformed(java.awt.event.ActionEvent evt) {

        if (txtNome.getText().trim().isEmpty()
                || txtEmail.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Preencha o nome e o email!");

            return;
        }

        casa casaSelecionada = (casa) cbCasa.getSelectedItem();

        if (casaSelecionada == null) {

            JOptionPane.showMessageDialog(this, "Selecione uma casa!");
            return;
        }

        try {

            usuario u;

            if (idMoradorEditando == 0) {

                u = new usuario();
                u.setTipo("Morador");
                u.setSenha("123");

            } else {

                u = usuarioService.buscarPorId(idMoradorEditando);

                if (u == null) {

                    JOptionPane.showMessageDialog(this,
                            "Morador não encontrado!");

                    return;
                }
            }

            u.setNome(txtNome.getText().trim());
            u.setEmail(txtEmail.getText().trim());
            u.setCelular(txtCelular.getText().trim());

            // RECUPERA A CASA ATUALIZADA DO BANCO
            casa casaAtualizada = casaService.listar().stream()
                    .filter(c -> c.getId() == casaSelecionada.getId())
                    .findFirst()
                    .orElse(null);

            if (casaAtualizada == null) {

                JOptionPane.showMessageDialog(this,
                        "Casa selecionada não encontrada!");

                return;
            }

            u.setCasa(casaAtualizada);

            if (idMoradorEditando == 0) {

                usuarioService.salvar(u);

                JOptionPane.showMessageDialog(this,
                        "Morador cadastrado com sucesso!");

            } else {

                usuarioService.atualizar(u);

                JOptionPane.showMessageDialog(this,
                        "Morador atualizado com sucesso!");
            }

            listarMoradores();
            limparCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar morador:\n" + e.getMessage());
        }
    }

    // EXCLUIR CASA OU MORADOR
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {

        int linhaCasa = tabelaCasas.getSelectedRow();
        int linhaMorador = tabelaMoradores.getSelectedRow();

        if (linhaCasa < 0 && linhaMorador < 0) {

            JOptionPane.showMessageDialog(this,
                    "Selecione um item para excluir!");

            return;
        }

        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir o item selecionado?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            if (linhaCasa >= 0) {

                int id = (int) tabelaCasas.getValueAt(linhaCasa, 0);

                casaService.excluir(id);

                JOptionPane.showMessageDialog(this,
                        "Casa excluída com sucesso!");

            } else {

                int id = (int) tabelaMoradores.getValueAt(linhaMorador, 0);

                usuarioService.excluir(id);

                JOptionPane.showMessageDialog(this,
                        "Morador excluído com sucesso!");
            }

            carregarDados();
            limparCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Erro ao excluir:\n" + e.getMessage());
        }
    }

    // EDITAR CASA
    private void btnEditarCasaActionPerformed(java.awt.event.ActionEvent evt) {

        int linha = tabelaCasas.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(this,
                    "Selecione uma casa para editar!");

            return;
        }

        idCasaEditando = (int) tabelaCasas.getValueAt(linha, 0);

        txtNumero.setText(
                tabelaCasas.getValueAt(linha, 1).toString()
        );

        txtBloco.setText(
                tabelaCasas.getValueAt(linha, 2).toString()
        );

        cbStatus.setSelectedItem(
                tabelaCasas.getValueAt(linha, 3).toString()
        );

        JOptionPane.showMessageDialog(this,
                "Edite os dados e clique em Salvar.");
    }

    // EDITAR MORADOR
    private void btnEditarmoradorActionPerformed(java.awt.event.ActionEvent evt) {

        int linha = tabelaMoradores.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(this,
                    "Selecione um morador para editar!");

            return;
        }

        idMoradorEditando = (int) tabelaMoradores.getValueAt(linha, 0);

        usuario u = usuarioService.buscarPorId(idMoradorEditando);

        if (u == null) {

            JOptionPane.showMessageDialog(this,
                    "Morador não encontrado!");

            return;
        }

        txtNome.setText(u.getNome());
        txtEmail.setText(u.getEmail());
        txtCelular.setText(u.getCelular());

        if (u.getCasa() != null) {

            for (int i = 0; i < cbCasa.getItemCount(); i++) {

                casa c = cbCasa.getItemAt(i);

                if (c.getId() == u.getCasa().getId()) {

                    cbCasa.setSelectedIndex(i);
                    break;
                }
            }
        }

        JOptionPane.showMessageDialog(this,
                "Edite os dados e clique em Salvar.");
    }
}