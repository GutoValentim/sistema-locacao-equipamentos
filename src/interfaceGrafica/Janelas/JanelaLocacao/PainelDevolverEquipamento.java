package interfaceGrafica.Janelas.JanelaLocacao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import modelo.Equipamento;
import modelo.Locacao;
import servico.CadastroLocacoes;

public class PainelDevolverEquipamento extends JPanel {
    private final CadastroLocacoes cadastroLocacoes;
    private final DefaultTableModel modeloTabela = new DefaultTableModel(
        new Object[] {"Código da locação", "Cliente", "ID do usuário", "Equipamentos", "Dias", "Início"},
        0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabelaLocacoes = new JTable(modeloTabela);
    private final JButton botaoDevolver = new JButton("Devolver equipamentos selecionados");

    public PainelDevolverEquipamento(CadastroLocacoes cadastroLocacoes) {
        this.cadastroLocacoes = cadastroLocacoes;
        this.setLayout(new BorderLayout(10, 10));

        JPanel painelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelTitulo.add(new JLabel("Selecione uma ou mais locações ativas para devolver os equipamentos."));

        tabelaLocacoes.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        this.add(painelTitulo, BorderLayout.NORTH);
        this.add(new JScrollPane(tabelaLocacoes), BorderLayout.CENTER);

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelAcoes.add(botaoDevolver);
        this.add(painelAcoes, BorderLayout.SOUTH);

        botaoDevolver.addActionListener(e -> devolverSelecionadas());
        atualizarLocacoesAtivas();
    }

    private void atualizarLocacoesAtivas() {
        modeloTabela.setRowCount(0);

        for (Locacao locacao : cadastroLocacoes.listarLocacoesAtivas()) {
            StringBuilder equipamentos = new StringBuilder();
            for (Equipamento equipamento : locacao.getListaAlugados()) {
                if (equipamentos.length() > 0) {
                    equipamentos.append(", ");
                }
                equipamentos.append(equipamento.getCodigo())
                    .append(" - ")
                    .append(equipamento.getDescricao());
            }

            modeloTabela.addRow(new Object[] {
                locacao.getCodigo(),
                locacao.getCliente().getNome(),
                locacao.getCliente().getIdentificacao(),
                equipamentos.toString(),
                locacao.getDias(),
                locacao.getDataInicio()
            });
        }
    }

    private void devolverSelecionadas() {
        int[] linhasSelecionadas = tabelaLocacoes.getSelectedRows();
        if (linhasSelecionadas.length == 0) {
            JOptionPane.showMessageDialog(
                this,
                "Selecione ao menos uma locação ativa.",
                "Nenhuma locação selecionada",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        List<Integer> codigosSelecionados = new ArrayList<>();
        for (int linha : linhasSelecionadas) {
            int linhaModelo = tabelaLocacoes.convertRowIndexToModel(linha);
            codigosSelecionados.add((Integer) modeloTabela.getValueAt(linhaModelo, 0));
        }

        final List<Locacao> devolvidas;
        try {
            devolvidas = cadastroLocacoes.devolverLocacoes(codigosSelecionados, LocalDate.now());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            mostrarErro(ex.getMessage());
            atualizarLocacoesAtivas();
            return;
        }

        NumberFormat formatoMoeda =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        StringBuilder resumoMultas = new StringBuilder("Devoluções registradas:");
        for (Locacao locacao : devolvidas) {
            resumoMultas.append("\nLocação ")
                .append(locacao.getCodigo())
                .append(": multa ")
                .append(formatoMoeda.format(locacao.calcularMulta()));
        }

        atualizarLocacoesAtivas();
        JOptionPane.showMessageDialog(this, resumoMultas.toString());
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(
            this,
            mensagem,
            "Não foi possível devolver os equipamentos",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
