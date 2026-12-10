package interfaceGrafica.Janelas.JanelaLocacao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import modelo.Equipamento;
import modelo.Locacao;
import servico.CadastroLocacoes;

public class PainelVisualizarLocacoes extends JPanel {
    private final CadastroLocacoes cadastroLocacoes;
    private final NumberFormat formatoMoeda =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
    private final JTextField campoIdentificacaoCliente = new JTextField(10);
    private final DefaultTableModel modeloTabela = new DefaultTableModel(
        new Object[] {
            "Código da locação",
            "ID do cliente",
            "Cliente",
            "Início",
            "Devolução",
            "Dias",
            "Equipamentos (código | descrição | valor)",
            "Total",
            "Multa",
            "Situação"
        },
        0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public PainelVisualizarLocacoes(CadastroLocacoes cadastroLocacoes) {
        this.cadastroLocacoes = cadastroLocacoes;
        this.setLayout(new BorderLayout(10, 10));

        JPanel painelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton botaoFiltrar = new JButton("Histórico do usuário");
        JButton botaoTodas = new JButton("Todas as locações");
        painelFiltro.add(new JLabel("ID do cliente:"));
        painelFiltro.add(campoIdentificacaoCliente);
        painelFiltro.add(botaoFiltrar);
        painelFiltro.add(botaoTodas);

        JTable tabelaLocacoes = new JTable(modeloTabela);
        this.add(painelFiltro, BorderLayout.NORTH);
        this.add(new JScrollPane(tabelaLocacoes), BorderLayout.CENTER);

        botaoFiltrar.addActionListener(e -> filtrarHistoricoCliente());
        botaoTodas.addActionListener(e -> carregarLocacoes(cadastroLocacoes.listarLocacoes()));
        carregarLocacoes(cadastroLocacoes.listarLocacoes());
    }

    private void filtrarHistoricoCliente() {
        final int identificacao;
        try {
            identificacao = Integer.parseInt(campoIdentificacaoCliente.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarErro("Informe um ID de cliente inteiro válido.");
            return;
        }

        try {
            List<Locacao> historico = cadastroLocacoes.historicoCliente(identificacao);
            carregarLocacoes(historico);
            if (historico.isEmpty()) {
                JOptionPane.showMessageDialog(this, "O cliente não possui locações no histórico.");
            }
        } catch (IllegalArgumentException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    private void carregarLocacoes(List<Locacao> locacoes) {
        modeloTabela.setRowCount(0);
        for (Locacao locacao : locacoes) {
            StringBuilder equipamentos = new StringBuilder();
            for (Equipamento equipamento : locacao.getListaAlugados()) {
                if (equipamentos.length() > 0) {
                    equipamentos.append("; ");
                }
                BigDecimal valorEquipamento =
                    BigDecimal.valueOf(equipamento.valorAluguel(locacao.getDias()));
                equipamentos.append(equipamento.getCodigo())
                    .append(" | ")
                    .append(equipamento.getDescricao())
                    .append(" | ")
                    .append(formatoMoeda.format(valorEquipamento));
            }

            modeloTabela.addRow(new Object[] {
                locacao.getCodigo(),
                locacao.getCliente().getIdentificacao(),
                locacao.getCliente().getNome(),
                locacao.getDataInicio(),
                locacao.getDataDevolucao() == null ? "-" : locacao.getDataDevolucao(),
                locacao.getDias(),
                equipamentos.toString(),
                formatoMoeda.format(locacao.calcularValorTotal()),
                formatoMoeda.format(locacao.calcularMulta()),
                locacao.getFinalizado() ? "Devolvida" : "Devolução pendente"
            });
        }
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(
            this,
            mensagem,
            "Consulta de locações",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
