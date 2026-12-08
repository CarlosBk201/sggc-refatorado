
package com.sggc.view;

import com.sggc.model.despesa;
import com.sggc.service.despesaService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

// Tela responsável pelo gerenciamento de despesas
public class despesaForm extends JPanel {

    private final despesaService despesaService = new despesaService();

    // Cores utilizadas na tela
    private final Color preto = new Color(25, 25, 25);
    private final Color cinzaEscuro = new Color(65, 65, 65);
    private final Color fundo = new Color(245, 245, 245);
    private final Color branco = Color.WHITE;

    private int idDespesaEditando = 0;

    // Formato da data
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Componentes da tela
    private JComboBox<String> cbCategoria;
    private JTextField txtDataDespesa;
    private JTextField txtValorDespesa;

    private JTable tabelaDespesas;
    private DefaultTableModel modeloTabela;

    // Construtor da tela
    public despesaForm() {

        criarInterface();
        carregarCategorias();
        listarDespesas();
    }

    // Monta a estrutura principal
    private void criarInterface() {

        setLayout(new BorderLayout(0, 0));
        setBackground(fundo);

        add(criarTabela(), BorderLayout.CENTER);
        add(criarCadastro(), BorderLayout.EAST);
    }

    // Cria a área da tabela de despesas
    private JPanel criarTabela() {

        JPanel painel = new JPanel(new BorderLayout(0, 20));
        painel.setBackground(fundo);

        painel.setBorder(
                BorderFactory.createEmptyBorder(35, 35, 35, 25)
        );

        JLabel titulo = new JLabel("Gerenciamento de Despesas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(preto);

        // Modelo da tabela
        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Categoria", "Valor", "Data"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaDespesas = new JTable(modeloTabela);

        // Aparência do conteúdo da tabela
        tabelaDespesas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabelaDespesas.setForeground(preto);
        tabelaDespesas.setBackground(branco);
        tabelaDespesas.setRowHeight(38);

        tabelaDespesas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabelaDespesas.setShowVerticalLines(false);
        tabelaDespesas.setShowHorizontalLines(true);
        tabelaDespesas.setGridColor(new Color(230, 230, 230));

        tabelaDespesas.setSelectionBackground(new Color(225, 225, 225));
        tabelaDespesas.setSelectionForeground(preto);

        tabelaDespesas.setFillsViewportHeight(true);
        tabelaDespesas.setIntercellSpacing(new Dimension(0, 1));

        // Cabeçalho da tabela
        tabelaDespesas.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        tabelaDespesas.getTableHeader().setBackground(preto);
        tabelaDespesas.getTableHeader().setForeground(branco);
        tabelaDespesas.getTableHeader().setOpaque(true);

        tabelaDespesas.getTableHeader().setPreferredSize(
                new Dimension(0, 44)
        );

        tabelaDespesas.getTableHeader().setReorderingAllowed(false);

        // Renderizador do cabeçalho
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

                        JLabel label = (JLabel)
                                super.getTableCellRendererComponent(
                                        tabela,
                                        valor,
                                        selecionado,
                                        foco,
                                        linha,
                                        coluna
                                );

                        label.setFont(
                                new Font("Segoe UI", Font.BOLD, 14)
                        );

                        label.setForeground(branco);
                        label.setBackground(preto);
                        label.setHorizontalAlignment(SwingConstants.LEFT);
                        label.setOpaque(true);

                        // Divisórias entre as colunas
                        label.setBorder(
                                BorderFactory.createCompoundBorder(
                                        BorderFactory.createMatteBorder(
                                                0, 0, 1, 1,
                                                new Color(85, 85, 85)
                                        ),
                                        BorderFactory.createEmptyBorder(
                                                0, 12, 0, 6
                                        )
                                )
                        );

                        return label;
                    }
                };

        tabelaDespesas.getTableHeader().setDefaultRenderer(
                renderizadorCabecalho
        );

        // Painel de rolagem
        JScrollPane scrollTabela = new JScrollPane(tabelaDespesas);

        scrollTabela.setBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 225, 225)
                )
        );

        scrollTabela.getViewport().setBackground(branco);

        // Botões de ação
        JPanel painelBotoes = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 5)
        );

        painelBotoes.setBackground(fundo);

        JButton btnDeletar = criarBotaoAcao("Deletar");
        JButton btnEditar = criarBotaoAcao("Editar");

        btnDeletar.addActionListener(e -> excluirDespesa());
        btnEditar.addActionListener(e -> editarDespesa());

        painelBotoes.add(btnDeletar);
        painelBotoes.add(btnEditar);

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(scrollTabela, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        return painel;
    }

    // Configura os botões de ação
    private JButton criarBotaoAcao(String texto) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        botao.setForeground(preto);
        botao.setBackground(branco);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setPreferredSize(new Dimension(150, 40));

        return botao;
    }

    // Cria o painel de cadastro
    private JPanel criarCadastro() {

        JPanel painel = new JPanel();

        painel.setBackground(branco);
        painel.setPreferredSize(new Dimension(430, 0));

        painel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 1, 0, 0,
                                new Color(225, 225, 225)
                        ),
                        BorderFactory.createEmptyBorder(
                                35, 30, 30, 30
                        )
                )
        );

        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Cadastro de Despesas");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titulo.setForeground(preto);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Campos do formulário
        cbCategoria = new JComboBox<>();

        txtDataDespesa = new JTextField();
        txtValorDespesa = new JTextField();

        configurarCampo(cbCategoria);
        configurarCampo(txtDataDespesa);
        configurarCampo(txtValorDespesa);

        // Máscaras automáticas
        aplicarMascaraData();
        aplicarMascaraValor();

        JLabel lblCategoria = criarLabel("Categoria:");
        JLabel lblData = criarLabel("Data (dd/MM/aaaa):");
        JLabel lblValor = criarLabel("Valor (R$):");

        // Botão salvar
        JButton btnSalvar = new JButton("Adicionar");

        btnSalvar.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btnSalvar.setForeground(branco);
        btnSalvar.setBackground(preto);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setBorderPainted(false);
        btnSalvar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalvar.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnSalvar.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        // Botão limpar
        JButton btnLimpar = new JButton("Limpar");

        btnLimpar.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btnLimpar.setForeground(preto);
        btnLimpar.setBackground(new Color(240, 240, 240));
        btnLimpar.setFocusPainted(false);
        btnLimpar.setBorderPainted(false);
        btnLimpar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLimpar.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnLimpar.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        btnSalvar.addActionListener(e -> salvarDespesa());
        btnLimpar.addActionListener(e -> limparCampos());

        painel.add(titulo);
        painel.add(Box.createVerticalStrut(55));

        painel.add(lblCategoria);
        painel.add(Box.createVerticalStrut(8));
        painel.add(cbCategoria);
        painel.add(Box.createVerticalStrut(25));

        painel.add(lblData);
        painel.add(Box.createVerticalStrut(8));
        painel.add(txtDataDespesa);
        painel.add(Box.createVerticalStrut(25));

        painel.add(lblValor);
        painel.add(Box.createVerticalStrut(8));
        painel.add(txtValorDespesa);
        painel.add(Box.createVerticalStrut(35));

        painel.add(btnSalvar);
        painel.add(Box.createVerticalStrut(15));
        painel.add(btnLimpar);

        return painel;
    }

    // Configura a aparência dos campos
    private void configurarCampo(JComponent campo) {

        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        campo.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40)
        );

        campo.setPreferredSize(
                new Dimension(350, 40)
        );
    }

    // Cria os textos dos campos
    private JLabel criarLabel(String texto) {

        JLabel label = new JLabel(texto);

        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(cinzaEscuro);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // Máscara automática da data
    private void aplicarMascaraData() {

        AbstractDocument documento =
                (AbstractDocument) txtDataDespesa.getDocument();

        documento.setDocumentFilter(new DocumentFilter() {

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String texto,
                    AttributeSet attr
            ) throws BadLocationException {

                substituirTexto(fb, offset, 0, texto);
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String texto,
                    AttributeSet attrs
            ) throws BadLocationException {

                substituirTexto(fb, offset, length, texto);
            }

            private void substituirTexto(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String texto
            ) throws BadLocationException {

                String atual = fb.getDocument().getText(
                        0,
                        fb.getDocument().getLength()
                );

                String entrada = texto == null ? "" : texto;

                String antes = atual.substring(0, offset);

                String digitosAntes = atual.replaceAll("[^0-9]", "");

                int inicio = antes.replaceAll("[^0-9]", "").length();

                int fim = inicio
                        + atual.substring(offset, offset + length)
                        .replaceAll("[^0-9]", "").length();

                String novosDigitos = entrada.replaceAll("[^0-9]", "");

                String resultado = digitosAntes.substring(0, inicio)
                        + novosDigitos
                        + digitosAntes.substring(fim);

                if (texto != null && !texto.isEmpty()
                        && novosDigitos.isEmpty()) {

                    resultado = digitosAntes;
                }

                if (resultado.length() > 8) {
                    resultado = resultado.substring(0, 8);
                }

                StringBuilder formatado = new StringBuilder();

                for (int i = 0; i < resultado.length(); i++) {

                    if (i == 2 || i == 4) {
                        formatado.append("/");
                    }

                    formatado.append(resultado.charAt(i));
                }

                fb.replace(
                        0,
                        fb.getDocument().getLength(),
                        formatado.toString(),
                        null
                );

                int quantidade = Math.min(
                        inicio + novosDigitos.length(),
                        resultado.length()
                );

                int posicao = 0;
                int encontrados = 0;

                while (posicao < formatado.length()
                        && encontrados < quantidade) {

                    if (Character.isDigit(formatado.charAt(posicao))) {
                        encontrados++;
                    }

                    posicao++;
                }

                final int posicaoFinal = posicao;

                SwingUtilities.invokeLater(() ->
                        txtDataDespesa.setCaretPosition(
                                Math.min(
                                        posicaoFinal,
                                        txtDataDespesa.getText().length()
                                )
                        )
                );
            }
        });
    }

    // Máscara automática do valor em reais
    private void aplicarMascaraValor() {

        AbstractDocument documento =
                (AbstractDocument) txtValorDespesa.getDocument();

        documento.setDocumentFilter(new DocumentFilter() {

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String texto,
                    AttributeSet attr
            ) throws BadLocationException {

                substituirTexto(fb, offset, 0, texto);
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String texto,
                    AttributeSet attrs
            ) throws BadLocationException {

                substituirTexto(fb, offset, length, texto);
            }

            // Trata os números digitados como centavos
            private void substituirTexto(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String texto
            ) throws BadLocationException {

                int tamanhoAtual = fb.getDocument().getLength();

                String atual = fb.getDocument().getText(
                        0,
                        tamanhoAtual
                );

                String digitos = atual.replaceAll("[^0-9]", "");

                while (digitos.length() > 2
                        && digitos.startsWith("0")) {

                    digitos = digitos.substring(1);
                }

                String entrada = texto == null ? "" : texto;

                String novosDigitos =
                        entrada.replaceAll("[^0-9]", "");

                if (offset == 0 && length == tamanhoAtual) {
                    digitos = "";
                }

                if (!novosDigitos.isEmpty()) {

                    digitos += novosDigitos;

                } else if (entrada.isEmpty() && length > 0) {

                    if (!digitos.isEmpty()) {
                        digitos = digitos.substring(
                                0,
                                digitos.length() - 1
                        );
                    }

                } else if (!entrada.isEmpty()) {

                    return;
                }

                // Limite de 10 dígitos do DECIMAL(10,2)
                if (digitos.length() > 10) {
                    digitos = digitos.substring(0, 10);
                }

                if (digitos.isEmpty()) {

                    fb.replace(
                            0,
                            tamanhoAtual,
                            "",
                            null
                    );

                    return;
                }

                BigDecimal valor = new BigDecimal(digitos)
                        .movePointLeft(2);

                NumberFormat formato =
                        NumberFormat.getNumberInstance(
                                new Locale("pt", "BR")
                        );

                formato.setMinimumFractionDigits(2);
                formato.setMaximumFractionDigits(2);

                String formatado = "R$ " + formato.format(valor);

                fb.replace(
                        0,
                        tamanhoAtual,
                        formatado,
                        null
                );

                SwingUtilities.invokeLater(() ->
                        txtValorDespesa.setCaretPosition(
                                txtValorDespesa.getText().length()
                        )
                );
            }
        });
    }

    // Carrega as categorias disponíveis
    private void carregarCategorias() {

        String[] categorias = {
                "Água",
                "Energia",
                "Limpeza",
                "Manutenção",
                "Segurança",
                "Jardinagem",
                "Administração",
                "Multa",
                "Equipamentos",
                "Outros"
        };

        cbCategoria.removeAllItems();

        for (String categoria : categorias) {
            cbCategoria.addItem(categoria);
        }
    }

    // Busca as despesas no banco e atualiza a tabela
    private void listarDespesas() {

        modeloTabela.setRowCount(0);

        try {

            for (despesa d : despesaService.listar()) {

                modeloTabela.addRow(new Object[]{
                        d.getId(),
                        d.getCategoria(),
                        "R$ " + NumberFormat.getNumberInstance(
                                new Locale("pt", "BR")
                        ).format(d.getValor()),
                        d.getData().format(formatter)
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar despesas:\n" + e.getMessage()
            );
        }
    }

    // Salva uma nova despesa ou atualiza uma existente
    private void salvarDespesa() {

        if (cbCategoria.getSelectedItem() == null
                || txtDataDespesa.getText().trim().isEmpty()
                || txtValorDespesa.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos!"
            );

            return;
        }

        try {

            String categoria =
                    cbCategoria.getSelectedItem().toString();

            LocalDate data = LocalDate.parse(
                    txtDataDespesa.getText().trim(),
                    formatter
            );

            // Converte o valor formatado para BigDecimal
            String valorTexto = txtValorDespesa.getText()
                    .trim()
                    .replace("R$", "")
                    .replace(" ", "")
                    .replace(".", "")
                    .replace(",", ".");

            BigDecimal valor = new BigDecimal(valorTexto);

            despesa d;

            if (idDespesaEditando != 0) {

                // Atualiza uma despesa existente
                d = despesaService.buscarPorId(idDespesaEditando);

                if (d == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Despesa não encontrada!"
                    );

                    limparCampos();
                    return;
                }

                d.setCategoria(categoria);
                d.setValor(valor);
                d.setData(data);

                despesaService.atualizar(d);

            } else {

                // Cadastra uma nova despesa
                d = new despesa();

                d.setCategoria(categoria);
                d.setValor(valor);
                d.setData(data);

                despesaService.salvar(d);
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Despesa salva com sucesso!"
            );

            limparCampos();
            listarDespesas();

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data inválida! Utilize o formato dd/MM/aaaa."
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Valor inválido! Digite um valor numérico."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar despesa:\n" + e.getMessage()
            );
        }
    }

    // Carrega os dados da despesa selecionada para edição
    private void editarDespesa() {

        int linha = tabelaDespesas.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma despesa!"
            );

            return;
        }

        int linhaModelo = tabelaDespesas.convertRowIndexToModel(linha);

        try {

            int id = Integer.parseInt(
                    modeloTabela.getValueAt(linhaModelo, 0).toString()
            );

            despesa d = despesaService.buscarPorId(id);

            if (d == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Despesa não encontrada!"
                );

                listarDespesas();
                return;
            }

            idDespesaEditando = d.getId();

            cbCategoria.setSelectedItem(d.getCategoria());

            // Reaplica o valor pela máscara de moeda
            txtValorDespesa.setText(
                    d.getValor()
                            .movePointRight(2)
                            .toBigInteger()
                            .toString()
            );

            txtDataDespesa.setText(
                    d.getData().format(formatter)
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar despesa:\n" + e.getMessage()
            );
        }
    }

    // Exclui a despesa selecionada
    private void excluirDespesa() {

        int linha = tabelaDespesas.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma despesa!"
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir esta despesa?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        int linhaModelo = tabelaDespesas.convertRowIndexToModel(linha);

        try {

            int id = Integer.parseInt(
                    modeloTabela.getValueAt(linhaModelo, 0).toString()
            );

            despesaService.excluir(id);

            JOptionPane.showMessageDialog(
                    this,
                    "Despesa removida com sucesso!"
            );

            limparCampos();
            listarDespesas();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível excluir a despesa.\n"
                            + "Verifique se existem pagamentos vinculados.\n\n"
                            + e.getMessage()
            );
        }
    }

    // Limpa os campos do formulário
    private void limparCampos() {

        idDespesaEditando = 0;

        if (cbCategoria.getItemCount() > 0) {
            cbCategoria.setSelectedIndex(0);
        }

        txtDataDespesa.setText("");
        txtValorDespesa.setText("");

        tabelaDespesas.clearSelection();
    }
}
