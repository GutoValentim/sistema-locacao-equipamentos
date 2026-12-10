package interfaceGrafica.Janelas.JanelaLocacao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import modelo.Cliente;
import modelo.Equipamento;
import modelo.Locacao;
import servico.CadastroClientes;
import servico.CadastroLocacoes;

public class PainelCadastrarLocacao extends JPanel {
    private final CadastroClientes cadastroClientes;
    private final CadastroLocacoes cadastroLocacoes;
    private final NumberFormat formatoMoeda =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
    private final JTextField campoIdentificacaoCliente = new JTextField(10);
    private final JTextField campoQuantidadeEquipamentos = new JTextField(8);
    private final JTextField campoQuantidadeDias = new JTextField(8);
    private final JButton botaoEscolherUsuario = new JButton("Escolher usuário");
    private final JButton botaoGerarCampos = new JButton("Definir quantidade");
    private final JButton botaoCadastrar = new JButton("Cadastrar locação");
    private final JPanel painelCabecalho = new JPanel(new BorderLayout(8, 8));
    private final JPanel painelOperacao = new JPanel(new BorderLayout(10, 10));
    private final JPanel painelCodigos = new JPanel();
    private final List<JTextField> camposCodigos = new ArrayList<>();
    private Cliente clienteSelecionado;

    public PainelCadastrarLocacao(
        CadastroClientes cadastroClientes,
        CadastroLocacoes cadastroLocacoes
    ) {
        this.cadastroClientes = cadastroClientes;
        this.cadastroLocacoes = cadastroLocacoes;
        this.setLayout(new BorderLayout(10, 10));

        JPanel painelEscolherUsuario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelEscolherUsuario.add(new JLabel("ID do usuário:"));
        painelEscolherUsuario.add(campoIdentificacaoCliente);
        painelEscolherUsuario.add(botaoEscolherUsuario);
        painelCabecalho.add(painelEscolherUsuario, BorderLayout.CENTER);

        JPanel painelQuantidade = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelQuantidade.add(new JLabel("Quantidade de equipamentos:"));
        painelQuantidade.add(campoQuantidadeEquipamentos);
        painelQuantidade.add(botaoGerarCampos);

        painelCodigos.setLayout(new BoxLayout(painelCodigos, BoxLayout.Y_AXIS));
        JScrollPane rolagemCodigos = new JScrollPane(painelCodigos);

        JPanel painelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelInferior.add(new JLabel("Quantidade de dias:"));
        painelInferior.add(campoQuantidadeDias);
        painelInferior.add(botaoCadastrar);

        painelOperacao.add(painelQuantidade, BorderLayout.NORTH);
        painelOperacao.add(rolagemCodigos, BorderLayout.CENTER);
        painelOperacao.add(painelInferior, BorderLayout.SOUTH);
        painelOperacao.setVisible(false);

        this.add(painelCabecalho, BorderLayout.NORTH);
        this.add(painelOperacao, BorderLayout.CENTER);

        botaoEscolherUsuario.addActionListener(e -> escolherUsuario());
        botaoGerarCampos.addActionListener(e -> gerarCamposDeCodigo());
        botaoCadastrar.addActionListener(e -> cadastrarLocacao());
    }

    private void escolherUsuario() {
        final int identificacao;
        try {
            identificacao = Integer.parseInt(campoIdentificacaoCliente.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarErro("Informe um ID de usuário inteiro válido.");
            return;
        }

        Cliente cliente = cadastroClientes.buscarCliente(identificacao);
        if (cliente == null) {
            mostrarErro("Não existe usuário cadastrado com o ID " + identificacao + ".");
            return;
        }

        clienteSelecionado = cliente;
        painelCabecalho.removeAll();
        painelCabecalho.add(
            new JLabel("Usuário: " + cliente.getNome() + "  |  ID: " + cliente.getIdentificacao()),
            BorderLayout.CENTER
        );
        painelOperacao.setVisible(true);
        painelCabecalho.revalidate();
        painelCabecalho.repaint();
        painelOperacao.revalidate();
        painelOperacao.repaint();
    }

    private void gerarCamposDeCodigo() {
        final int quantidade;
        try {
            quantidade = Integer.parseInt(campoQuantidadeEquipamentos.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarErro("Informe uma quantidade inteira válida.");
            return;
        }

        if (quantidade <= 0) {
            mostrarErro("A quantidade de equipamentos deve ser maior que zero.");
            return;
        }

        camposCodigos.clear();
        painelCodigos.removeAll();
        for (int i = 0; i < quantidade; i++) {
            JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT));
            linha.add(new JLabel("Equipamento " + ((long) i + 1) + " - código:"));
            JTextField campoCodigo = new JTextField(16);
            camposCodigos.add(campoCodigo);
            linha.add(campoCodigo);
            painelCodigos.add(linha);
        }

        painelCodigos.revalidate();
        painelCodigos.repaint();
    }

    private void cadastrarLocacao() {
        if (clienteSelecionado == null) {
            mostrarErro("Escolha um usuário antes de cadastrar a locação.");
            return;
        }
        if (camposCodigos.isEmpty()) {
            mostrarErro("Defina a quantidade e preencha os códigos dos equipamentos.");
            return;
        }

        final int dias;
        try {
            dias = Integer.parseInt(campoQuantidadeDias.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarErro("Informe uma quantidade inteira válida de dias.");
            return;
        }
        List<Integer> codigosEquipamentos = new ArrayList<>();
        for (int i = 0; i < camposCodigos.size(); i++) {
            final int codigo;
            try {
                codigo = Integer.parseInt(camposCodigos.get(i).getText().trim());
            } catch (NumberFormatException ex) {
                mostrarErro("O código do Equipamento " + (i + 1) + " deve ser um número inteiro.");
                return;
            }
            codigosEquipamentos.add(codigo);
        }

        try {
            Locacao locacao = cadastroLocacoes.cadastrarLocacao(
                clienteSelecionado.getIdentificacao(),
                dias,
                codigosEquipamentos
            );
            exibirResumo(locacao);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    private void exibirResumo(Locacao locacao) {
        DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[] {"Código", "Descrição", "Valor"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Equipamento equipamento : locacao.getListaAlugados()) {
            BigDecimal valorEquipamento =
                BigDecimal.valueOf(equipamento.valorAluguel(locacao.getDias()));
            modeloTabela.addRow(new Object[] {
                equipamento.getCodigo(),
                equipamento.getDescricao(),
                formatoMoeda.format(valorEquipamento)
            });
        }

        JPanel painelResumo = new JPanel(new BorderLayout(10, 10));
        painelResumo.add(
            new JLabel("Locação cadastrada. Código: " + locacao.getCodigo()),
            BorderLayout.NORTH
        );
        painelResumo.add(new JScrollPane(new JTable(modeloTabela)), BorderLayout.CENTER);
        painelResumo.add(
            new JLabel("Valor total: " + formatoMoeda.format(locacao.calcularValorTotal())),
            BorderLayout.SOUTH
        );

        painelOperacao.removeAll();
        painelOperacao.add(painelResumo, BorderLayout.CENTER);
        painelOperacao.revalidate();
        painelOperacao.repaint();
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(
            this,
            mensagem,
            "Não foi possível cadastrar a locação",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
