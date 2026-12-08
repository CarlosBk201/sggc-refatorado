
package com.sggc.view;

import com.sggc.model.casa;
import com.sggc.model.pagamento;
import com.sggc.service.casaService;
import com.sggc.service.pagamentoService;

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
import java.util.List;
import java.util.Locale;

// Tela responsável pelo cadastro e gerenciamento de pagamentos
public class pagamentoForm extends JPanel {

    private final pagamentoService pagamentoService = new pagamentoService();
    private final casaService casaService = new casaService();

    // Cores utilizadas na tela
    private final Color preto = new Color(25, 25, 25);
    private final Color cinzaEscuro = new Color(65, 65, 65);
    private final Color fundo = new Color(245, 245, 245);
    private final Color branco = Color.WHITE;

    private int idPagamentoEditando = 0;

    // Formato da data
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Componentes da tela
    private JComboBox<casaOpcao> cbCasa;
    private JComboBox<String> cbStatus;

    private JTextField txtValor;
    private JTextField txtData;

    private JTable tabelaPagamentos;
    private DefaultTableModel modeloTabela;

    // Construtor da tela
    public pagamentoForm() {

        criarInterface();
        carregarCasas();
        listarPagamentos();
    }

    // Monta a estrutura principal
    private void criarInterface() {

        setLayout(new BorderLayout(0, 0));
        setBackground(fundo);

        add(criarTabela(), BorderLayout.CENTER);
        add(criarCadastro(), BorderLayout.EAST);
    }

    // Cria a tabela de pagamentos
    private JPanel criarTabela() {

        JPanel painel = new JPanel(new BorderLayout(0, 20));
        painel.setBackground(fundo);
        painel.setBorder(
                BorderFactory.createEmptyBorder(35, 35, 35, 25)
        );

        JLabel titulo = new JLabel("Gerenciamento de Pagamentos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(preto);

        // Colunas da tabela
        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Valor", "Data", "Casa", "Status"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaPagamentos = new JTable(modeloTabela);
        tabelaPagamentos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabelaPagamentos.setRowHeight(38);
        tabelaPagamentos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        tabelaPagamentos.setShowVerticalLines(false);
        tabelaPagamentos.setGridColor(new Color(230, 230, 230));
        tabelaPagamentos.setSelectionBackground(new Color(220, 220, 220));
        tabelaPagamentos.setSelectionForeground(preto);

        // Aparência do cabeçalho
        tabelaPagamentos.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        tabelaPagamentos.getTableHeader().setBackground(preto);
        tabelaPagamentos.getTableHeader().setForeground(branco);
        tabelaPagamentos.getTableHeader().setOpaque(true);
        tabelaPagamentos.getTableHeader().setPreferredSize(
                new Dimension(0, 45)
        );

        // Alinhamento do cabeçalho
        DefaultTableCellRenderer renderizadorCabecalho =
                new DefaultTableCellRenderer();

        renderizadorCabecalho.setHorizontalAlignment(
                SwingConstants.LEFT
        );
        renderizadorCabecalho.setBackground(preto);
        renderizadorCabecalho.setForeground(branco);
        renderizadorCabecalho.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
        renderizadorCabecalho.setOpaque(true);
        renderizadorCabecalho.setBorder(
                BorderFactory.createEmptyBorder(0, 12, 0, 8)
        );

        for (int i = 0;
             i < tabelaPagamentos.getColumnModel().getColumnCount();
             i++) {

            tabelaPagamentos.getColumnModel()
                    .getColumn(i)
                    .setHeaderRenderer(renderizadorCabecalho);
        }

        // Formatação das células
        DefaultTableCellRenderer renderizadorCelulas =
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

                        super.getTableCellRendererComponent(
                                tabela,
                                valor,
                                selecionado,
                                foco,
                                linha,
                                coluna
                        );

                        setBorder(
                                BorderFactory.createEmptyBorder(0, 12, 0, 8)
                        );

                        if (valor instanceof BigDecimal) {

                            NumberFormat formato =
                                    NumberFormat.getCurrencyInstance(
                                            new Locale("pt", "BR")
                                    );

                            setText(formato.format(valor));
                        }

                        if (valor instanceof LocalDate) {
                            setText(((LocalDate) valor).format(formatter));
                        }

                        return this;
                    }
                };

        renderizadorCelulas.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        for (int i = 0;
             i < tabelaPagamentos.getColumnModel().getColumnCount();
             i++) {

            tabelaPagamentos.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderizadorCelulas);
        }

        JScrollPane scrollTabela = new JScrollPane(tabelaPagamentos);
        scrollTabela.setBorder(
                BorderFactory.createLineBorder(new Color(225, 225, 225))
        );
        scrollTabela.getViewport().setBackground(branco);

        // Botões de edição e exclusão
        JPanel painelBotoes = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 5)
        );
        painelBotoes.setBackground(fundo);

        JButton btnDeletar = criarBotaoAcao("Deletar");
        JButton btnEditar = criarBotaoAcao("Editar");

        btnDeletar.addActionListener(e -> excluirPagamento());
        btnEditar.addActionListener(e -> editarPagamento());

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
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setPreferredSize(new Dimension(150, 40));

        return botao;
    }

    // Cria o painel de cadastro
    private JPanel criarCadastro() {

        JPanel painel = new JPanel();
        painel.setBackground(branco);
        painel.setPreferredSize(new Dimension(430, 0));

        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 1, 0, 0, new Color(225, 225, 225)
                ),
                BorderFactory.createEmptyBorder(35, 30, 30, 30)
        ));

        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Cadastro de Pagamentos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titulo.setForeground(preto);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Campos do formulário
        txtValor = new JTextField();
        txtData = new JTextField();

        cbCasa = new JComboBox<>();
        cbStatus = new JComboBox<>(
                new String[]{"Pago", "Pendente"}
        );

        configurarCampo(txtValor);
        configurarCampo(txtData);
        configurarCampo(cbCasa);
        configurarCampo(cbStatus);

        // Aplica as máscaras automáticas
        aplicarMascaraValor();
        aplicarMascaraData();

        JLabel lblValor = criarLabel("Valor (R$):");
        JLabel lblData = criarLabel("Data (dd/MM/aaaa):");
        JLabel lblCasa = criarLabel("Casa:");
        JLabel lblStatus = criarLabel("Status:");

        // Botão para salvar
        JButton btnSalvar = new JButton("Adicionar");
        btnSalvar.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btnSalvar.setForeground(branco);
        btnSalvar.setBackground(preto);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalvar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSalvar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        // Botão para limpar
        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btnLimpar.setForeground(preto);
        btnLimpar.setBackground(new Color(240, 240, 240));
        btnLimpar.setFocusPainted(false);
        btnLimpar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLimpar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLimpar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        btnSalvar.addActionListener(e -> salvarPagamento());
        btnLimpar.addActionListener(e -> limparCampos());

        painel.add(titulo);
        painel.add(Box.createVerticalStrut(55));

        painel.add(lblValor);
        painel.add(Box.createVerticalStrut(8));
        painel.add(txtValor);
        painel.add(Box.createVerticalStrut(25));

        painel.add(lblData);
        painel.add(Box.createVerticalStrut(8));
        painel.add(txtData);
        painel.add(Box.createVerticalStrut(25));

        painel.add(lblCasa);
        painel.add(Box.createVerticalStrut(8));
        painel.add(cbCasa);
        painel.add(Box.createVerticalStrut(25));

        painel.add(lblStatus);
        painel.add(Box.createVerticalStrut(8));
        painel.add(cbStatus);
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
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setPreferredSize(new Dimension(350, 40));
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
                (AbstractDocument) txtData.getDocument();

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

                int tamanhoAtual = fb.getDocument().getLength();

                String atual = fb.getDocument().getText(
                        0,
                        tamanhoAtual
                );

                String entrada = texto == null ? "" : texto;

                String digitosAtuais = atual.replaceAll("[^0-9]", "");

                int inicio = atual.substring(0, offset)
                        .replaceAll("[^0-9]", "").length();

                int fim = inicio
                        + atual.substring(offset, offset + length)
                        .replaceAll("[^0-9]", "").length();

                String novosDigitos = entrada.replaceAll("[^0-9]", "");

                // Permite substituir todo o conteúdo
                if (offset == 0 && length == tamanhoAtual) {
                    inicio = 0;
                    fim = digitosAtuais.length();
                }

                String resultado = digitosAtuais.substring(0, inicio)
                        + novosDigitos
                        + digitosAtuais.substring(fim);

                if (!entrada.isEmpty() && novosDigitos.isEmpty()) {
                    return;
                }

                if (resultado.length() > 8) {
                    resultado = resultado.substring(0, 8);
                }

                // Formata a data com barras
                StringBuilder formatado = new StringBuilder();

                for (int i = 0; i < resultado.length(); i++) {

                    if (i == 2 || i == 4) {
                        formatado.append("/");
                    }

                    formatado.append(resultado.charAt(i));
                }

                fb.replace(
                        0,
                        tamanhoAtual,
                        formatado.toString(),
                        null
                );

                // Posiciona o cursor depois dos números digitados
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
                        txtData.setCaretPosition(
                                Math.min(
                                        posicaoFinal,
                                        txtData.getText().length()
                                )
                        )
                );
            }
        });
    }

    // Máscara automática do valor em reais
    private void aplicarMascaraValor() {

        AbstractDocument documento =
                (AbstractDocument) txtValor.getDocument();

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

                // Remove o zero usado apenas na exibição de centavos
                while (digitos.length() > 2 && digitos.startsWith("0")) {
                    digitos = digitos.substring(1);
                }

                String entrada = texto == null ? "" : texto;
                String novosDigitos = entrada.replaceAll("[^0-9]", "");

                // Permite substituir todo o valor
                if (offset == 0 && length == tamanhoAtual) {
                    digitos = "";
                }

                // Acrescenta os números digitados
                if (!novosDigitos.isEmpty()) {

                    digitos += novosDigitos;

                } else if (entrada.isEmpty() && length > 0) {

                    // Backspace remove o último dígito
                    if (!digitos.isEmpty()) {
                        digitos = digitos.substring(0, digitos.length() - 1);
                    }

                } else if (!entrada.isEmpty()) {

                    // Impede letras e símbolos
                    return;
                }

                // Limite de 10 dígitos para DECIMAL(10,2)
                if (digitos.length() > 10) {
                    digitos = digitos.substring(0, 10);
                }

                // Limpa o campo quando não há valor
                if (digitos.isEmpty()) {

                    fb.replace(
                            0,
                            tamanhoAtual,
                            "",
                            null
                    );

                    return;
                }

                // Converte os dígitos em reais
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

                // Mantém o cursor no final do campo
                SwingUtilities.invokeLater(() ->
                        txtValor.setCaretPosition(
                                txtValor.getText().length()
                        )
                );
            }
        });
    }

    // Carrega as casas disponíveis
    private void carregarCasas() {

        cbCasa.removeAllItems();

        try {

            List<casa> lista = casaService.listar();

            for (casa c : lista) {
                cbCasa.addItem(new casaOpcao(c));
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar casas:\n" + e.getMessage()
            );
        }
    }

    // Busca os pagamentos no banco e atualiza a tabela
    private void listarPagamentos() {

        modeloTabela.setRowCount(0);

        try {

            List<pagamento> lista = pagamentoService.listar();

            for (pagamento p : lista) {

                String casaTexto = "Não vinculada";

                if (p.getCasa() != null) {

                    casaTexto = p.getCasa().getNumero()
                            + " - Bloco "
                            + p.getCasa().getBloco();
                }

                modeloTabela.addRow(new Object[]{
                        p.getId(),
                        p.getValor(),
                        p.getData(),
                        casaTexto,
                        p.getStatus()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar pagamentos:\n" + e.getMessage()
            );
        }
    }

    // Salva um novo pagamento ou atualiza um existente
    private void salvarPagamento() {

        if (txtValor.getText().trim().isEmpty()
                || txtData.getText().trim().isEmpty()
                || cbCasa.getSelectedItem() == null
                || cbStatus.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos!"
            );

            return;
        }

        try {

            // Converte o valor formatado para BigDecimal
            String valorTexto = txtValor.getText()
                    .trim()
                    .replace("R$", "")
                    .replace(" ", "")
                    .replace(".", "")
                    .replace(",", ".");

            BigDecimal valor = new BigDecimal(valorTexto);

            LocalDate data = LocalDate.parse(
                    txtData.getText().trim(),
                    formatter
            );

            casaOpcao casaSelecionada =
                    (casaOpcao) cbCasa.getSelectedItem();

            if (casaSelecionada == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecione uma casa!"
                );

                return;
            }

            pagamento p;

            // Atualiza um pagamento existente
            if (idPagamentoEditando != 0) {

                p = pagamentoService.buscarPorId(idPagamentoEditando);

                if (p == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Pagamento não encontrado!"
                    );

                    limparCampos();
                    return;
                }

                p.setValor(valor);
                p.setData(data);
                p.setCasa(casaSelecionada.getCasa());
                p.setStatus(cbStatus.getSelectedItem().toString());

                pagamentoService.atualizar(p);

            } else {

                // Cadastra um novo pagamento
                p = new pagamento();

                p.setValor(valor);
                p.setData(data);
                p.setCasa(casaSelecionada.getCasa());
                p.setStatus(cbStatus.getSelectedItem().toString());

                pagamentoService.salvar(p);
            }

            JOptionPane.showMessageDialog(
                    this,
                    idPagamentoEditando != 0
                            ? "Pagamento atualizado com sucesso!"
                            : "Pagamento cadastrado com sucesso!"
            );

            limparCampos();
            listarPagamentos();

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
                    "Erro ao salvar pagamento:\n" + e.getMessage()
            );
        }
    }

    // Carrega os dados do pagamento selecionado para edição
    private void editarPagamento() {

        int linha = tabelaPagamentos.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um pagamento!"
            );

            return;
        }

        int linhaModelo =
                tabelaPagamentos.convertRowIndexToModel(linha);

        try {

            int id = Integer.parseInt(
                    modeloTabela.getValueAt(linhaModelo, 0).toString()
            );

            pagamento p = pagamentoService.buscarPorId(id);

            if (p == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Pagamento não encontrado!"
                );

                listarPagamentos();
                return;
            }

            idPagamentoEditando = p.getId();

            // Carrega o valor na máscara como centavos
            txtValor.setText(
                    p.getValor().movePointRight(2).toBigInteger().toString()
            );

            txtData.setText(
                    p.getData().format(formatter)
            );

            cbStatus.setSelectedItem(p.getStatus());

            if (p.getCasa() != null) {

                selecionarCasa(p.getCasa().getId());

            } else {

                cbCasa.setSelectedIndex(-1);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar pagamento:\n" + e.getMessage()
            );
        }
    }

    // Seleciona a casa vinculada ao pagamento
    private void selecionarCasa(int idCasa) {

        for (int i = 0; i < cbCasa.getItemCount(); i++) {

            casaOpcao opcao = cbCasa.getItemAt(i);

            if (opcao.getCasa().getId() == idCasa) {

                cbCasa.setSelectedIndex(i);
                return;
            }
        }

        cbCasa.setSelectedIndex(-1);
    }

    // Exclui o pagamento selecionado
    private void excluirPagamento() {

        int linha = tabelaPagamentos.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um pagamento!"
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este pagamento?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        int linhaModelo =
                tabelaPagamentos.convertRowIndexToModel(linha);

        try {

            int id = Integer.parseInt(
                    modeloTabela.getValueAt(linhaModelo, 0).toString()
            );

            pagamentoService.excluir(id);

            JOptionPane.showMessageDialog(
                    this,
                    "Pagamento removido com sucesso!"
            );

            limparCampos();
            listarPagamentos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível excluir o pagamento.\n"
                            + "Verifique se existem despesas vinculadas.\n\n"
                            + e.getMessage()
            );
        }
    }

    // Limpa os campos do formulário
    private void limparCampos() {

        idPagamentoEditando = 0;

        txtValor.setText("");
        txtData.setText("");

        if (cbCasa.getItemCount() > 0) {
            cbCasa.setSelectedIndex(0);
        }

        if (cbStatus.getItemCount() > 0) {
            cbStatus.setSelectedIndex(0);
        }

        tabelaPagamentos.clearSelection();
    }

    // Representa uma casa dentro do ComboBox
    private static class casaOpcao {

        private final casa casa;

        public casaOpcao(casa casa) {
            this.casa = casa;
        }

        public casa getCasa() {
            return casa;
        }

        @Override
        public String toString() {

            return casa.getNumero()
                    + " - Bloco "
                    + casa.getBloco();
        }
    }
}
