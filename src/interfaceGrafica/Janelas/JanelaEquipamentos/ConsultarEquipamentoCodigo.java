package interfaceGrafica.Janelas.JanelaEquipamentos;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import modelo.Equipamento;
import servico.CadastroEquipamentos;

public class ConsultarEquipamentoCodigo extends JPanel {
    private final CadastroEquipamentos cadastroEquipamentos;
    private final JTextField campoCodigo = new JTextField(12);
    private final JButton botaoConsultar = new JButton("Consultar");
    private final JTextArea areaDetalhes = new JTextArea();

    public ConsultarEquipamentoCodigo(CadastroEquipamentos cadastroEquipamentos) {
        this.cadastroEquipamentos = cadastroEquipamentos;
        this.setLayout(new BorderLayout(10, 10));

        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBusca.add(new JLabel("Código do equipamento:"));
        painelBusca.add(campoCodigo);
        painelBusca.add(botaoConsultar);

        areaDetalhes.setEditable(false);
        areaDetalhes.setLineWrap(true);
        areaDetalhes.setWrapStyleWord(true);
        this.add(painelBusca, BorderLayout.NORTH);
        this.add(new JScrollPane(areaDetalhes), BorderLayout.CENTER);

        botaoConsultar.addActionListener(e -> consultarEquipamento());
    }

    private void consultarEquipamento() {
        final int codigo;
        try {
            codigo = Integer.parseInt(campoCodigo.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarErro("Informe um código inteiro válido.");
            return;
        }

        Equipamento equipamento = cadastroEquipamentos.buscarEquipamento(codigo);
        if (equipamento == null) {
            areaDetalhes.setText("");
            mostrarErro("Não existe equipamento cadastrado com o código " + codigo + ".");
            return;
        }

        NumberFormat formatoMoeda =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        areaDetalhes.setText(
            "Código: " + equipamento.getCodigo()
                + "\nDescrição: " + equipamento.getDescricao()
                + "\nValor da diária: " + formatoMoeda.format(equipamento.getValorDiaria())
                + "\nDisponibilidade: "
                + (equipamento.estaDisponivel() ? "Disponível" : "Indisponível")
                + "\nClassificação: " + equipamento.getClassificacao()
                + "\nDetalhes: " + equipamento.getDetalhesEspecificos()
        );
        areaDetalhes.setCaretPosition(0);
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(
            this,
            mensagem,
            "Consulta de equipamento",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
