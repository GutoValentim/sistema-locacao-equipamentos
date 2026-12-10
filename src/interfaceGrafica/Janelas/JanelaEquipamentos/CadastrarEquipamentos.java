package interfaceGrafica.Janelas.JanelaEquipamentos;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import modelo.Equipamento;
import servico.CadastroEquipamentos;

public class CadastrarEquipamentos extends JPanel {
    private final JTextField campoCodigo = new JTextField();
    private final JTextField campoDescricao = new JTextField();
    private final JTextField campoValorDiaria = new JTextField();
    private final JLabel rotuloCodigo = new JLabel("Código:");
    private final JLabel rotuloDescricao = new JLabel("Descrição:");
    private final JLabel rotuloValorDiaria = new JLabel("Valor da Diária:");
    private final JButton botaoCadastrar = new JButton("Cadastrar");

    private final JLabel rotuloTipoEquipamento = new JLabel("Tipo de equipamento:");
    private final JRadioButton opcaoIluminacao = new JRadioButton("Iluminação");
    private final JRadioButton opcaoSom = new JRadioButton("Som");
    private final JRadioButton opcaoProjecao = new JRadioButton("Projeção");
    private final ButtonGroup grupoTipoEquipamento = new ButtonGroup();

    private final JLabel rotuloAtributo1 = new JLabel();
    private final JLabel rotuloAtributo2 = new JLabel();
    private final JTextField campoAtributo1 = new JTextField();
    private final JTextField campoAtributo2 = new JTextField();
    private final JComboBox<String> comboAtributo1 = new JComboBox<>();
    private final CadastroEquipamentos cadastroEquipamentos;

    public CadastrarEquipamentos(CadastroEquipamentos cadastroEquipamentos) {
        this.cadastroEquipamentos = cadastroEquipamentos;
        this.setLayout(null);

        rotuloCodigo.setBounds(100, 50, 150, 30);
        campoCodigo.setBounds(260, 50, 200, 30);
        rotuloDescricao.setBounds(100, 100, 150, 30);
        campoDescricao.setBounds(260, 100, 200, 30);
        rotuloValorDiaria.setBounds(100, 150, 150, 30);
        campoValorDiaria.setBounds(260, 150, 200, 30);

        rotuloTipoEquipamento.setBounds(100, 210, 150, 30);
        opcaoIluminacao.setBounds(260, 210, 120, 30);
        opcaoSom.setBounds(380, 210, 80, 30);
        opcaoProjecao.setBounds(460, 210, 110, 30);

        rotuloAtributo1.setBounds(100, 270, 150, 30);
        campoAtributo1.setBounds(260, 270, 200, 30);
        comboAtributo1.setBounds(260, 270, 200, 30);
        rotuloAtributo2.setBounds(100, 320, 150, 30);
        campoAtributo2.setBounds(260, 320, 200, 30);
        botaoCadastrar.setBounds(260, 380, 200, 50);

        grupoTipoEquipamento.add(opcaoIluminacao);
        grupoTipoEquipamento.add(opcaoSom);
        grupoTipoEquipamento.add(opcaoProjecao);

        this.add(rotuloCodigo);
        this.add(campoCodigo);
        this.add(rotuloDescricao);
        this.add(campoDescricao);
        this.add(rotuloValorDiaria);
        this.add(campoValorDiaria);
        this.add(rotuloTipoEquipamento);
        this.add(opcaoIluminacao);
        this.add(opcaoSom);
        this.add(opcaoProjecao);
        this.add(rotuloAtributo1);
        this.add(campoAtributo1);
        this.add(comboAtributo1);
        this.add(rotuloAtributo2);
        this.add(campoAtributo2);
        this.add(botaoCadastrar);

        opcaoIluminacao.addActionListener(e -> configurarCamposEspecificos());
        opcaoSom.addActionListener(e -> configurarCamposEspecificos());
        opcaoProjecao.addActionListener(e -> configurarCamposEspecificos());

        configurarCamposEspecificos();

        botaoCadastrar.addActionListener(e -> {
            try {
                Equipamento equipamento = cadastrarEquipamento();
                JOptionPane.showMessageDialog(
                    this,
                    "Equipamento cadastrado: " + equipamento.getDescricao()
                        + ", código: " + equipamento.getCodigo()
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Dados inválidos",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    private void configurarCamposEspecificos() {
        if (opcaoIluminacao.isSelected()) {
            rotuloAtributo1.setText("Tipo de iluminação:");
            rotuloAtributo2.setText("Potência (W):");
            comboAtributo1.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[] {"LED", "Refletor", "Laser"}
            ));
        } else if (opcaoSom.isSelected()) {
            rotuloAtributo1.setText("Potência (W):");
            rotuloAtributo2.setText("Quantidade de canais:");
        } else if (opcaoProjecao.isSelected()) {
            rotuloAtributo1.setText("Resolução:");
            rotuloAtributo2.setText("Luminosidade (lúmens):");
            comboAtributo1.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[] {"HD", "Full HD", "4K"}
            ));
        }

        boolean mostrarSelecao = opcaoIluminacao.isSelected() || opcaoProjecao.isSelected();
        boolean mostrarAtributos = mostrarSelecao || opcaoSom.isSelected();
        rotuloAtributo1.setVisible(mostrarAtributos);
        campoAtributo1.setVisible(opcaoSom.isSelected());
        comboAtributo1.setVisible(mostrarSelecao);
        rotuloAtributo2.setVisible(mostrarAtributos);
        campoAtributo2.setVisible(mostrarAtributos);
        revalidate();
        repaint();
    }

    private Equipamento cadastrarEquipamento() {
        if (!opcaoIluminacao.isSelected()
            && !opcaoSom.isSelected()
            && !opcaoProjecao.isSelected()) {
            throw new IllegalArgumentException("Selecione um tipo de equipamento.");
        }

        int codigo = converterInteiro(campoCodigo, "Código");
        String descricao = campoDescricao.getText().trim();
        double valorDiaria = converterDecimal(campoValorDiaria, "Valor da diária");

        if (opcaoIluminacao.isSelected()) {
            return cadastroEquipamentos.cadastrarIluminacao(
                codigo,
                descricao,
                valorDiaria,
                (String) comboAtributo1.getSelectedItem(),
                converterInteiro(campoAtributo2, "Potência")
            );
        }
        if (opcaoSom.isSelected()) {
            return cadastroEquipamentos.cadastrarSom(
                codigo,
                descricao,
                valorDiaria,
                converterInteiro(campoAtributo1, "Potência"),
                converterInteiro(campoAtributo2, "Quantidade de canais")
            );
        }
        if (opcaoProjecao.isSelected()) {
            return cadastroEquipamentos.cadastrarProjecao(
                codigo,
                descricao,
                valorDiaria,
                (String) comboAtributo1.getSelectedItem(),
                converterInteiro(campoAtributo2, "Luminosidade")
            );
        }

        throw new IllegalArgumentException("Selecione um tipo de equipamento.");
    }

    private int converterInteiro(JTextField campo, String nomeCampo) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(nomeCampo + " deve ser um número inteiro.");
        }
    }

    private double converterDecimal(JTextField campo, String nomeCampo) {
        try {
            return Double.parseDouble(campo.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(nomeCampo + " deve ser um número válido.");
        }
    }
}
