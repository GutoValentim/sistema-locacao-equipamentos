package interfaceGrafica.Janelas.JanelaEquipamentos;

import java.awt.BorderLayout;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modelo.Equipamento;
import servico.CadastroEquipamentos;

public class VisualizarCadastrados extends JPanel {
    public VisualizarCadastrados(
        CadastroEquipamentos cadastroEquipamentos,
        boolean somenteDisponiveis
    ) {
        this.setLayout(new BorderLayout(10, 10));

        List<Equipamento> equipamentos = somenteDisponiveis
            ? cadastroEquipamentos.listarEquipamentosDisponiveis()
            : cadastroEquipamentos.listarEquipamentos();
        NumberFormat formatoMoeda =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

        DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[] {
                "Código",
                "Descrição",
                "Preço diária",
                "Disponível",
                "Classificação",
                "Características específicas"
            },
            0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Equipamento equipamento : equipamentos) {
            modeloTabela.addRow(new Object[] {
                equipamento.getCodigo(),
                equipamento.getDescricao(),
                formatoMoeda.format(equipamento.getValorDiaria()),
                equipamento.estaDisponivel() ? "Sim" : "Não",
                equipamento.getClassificacao(),
                equipamento.getDetalhesEspecificos()
            });
        }

        this.add(
            new JLabel(somenteDisponiveis ? "Equipamentos disponíveis" : "Equipamentos cadastrados"),
            BorderLayout.NORTH
        );
        this.add(new JScrollPane(new JTable(modeloTabela)), BorderLayout.CENTER);
    }
}
