package interfaceGrafica.Janelas.JanelaEquipamentos;

import javax.swing.JPanel;
import javax.swing.JButton;

import servico.CadastroEquipamentos;

/*
    A Janela de Equipamentos precisa de:
        - Botão para cadastrar equipamento
        - Botão para visualizar equipamentos cadastrados (gera lista de equipamentos cadastrados) para consulta
        - Botão para consultar equipamento por código
*/

public class PainelEquipamentos extends JPanel {
    // botaoCadastrarEquipamento -> Recebe Código, Descrição, Valor da Diária e Tipo de Equipamento
    // botaoVisualizarEquipamentos -> Gera uma lista de equipamentos cadastrados, com Código, Descrição, Valor da Diária e Tipo de Equipamento
    // botaoConsultarEquipamento -> Permite consultar um equipamento pelo código
    JButton botaoCadastrarEquipamento = new JButton("Cadastrar Equipamento");
    JButton botaoVisualizarEquipamentos = new JButton("Visualizar Equipamentos");
    JButton botaoConsultarEquipamento = new JButton("Consultar Equipamento");
    JButton botaoEquipamentosDisponiveis = new JButton("Equipamentos Disponíveis");

    private final CadastroEquipamentos cadastroEquipamentos;

    public PainelEquipamentos(CadastroEquipamentos cadastroEquipamentos) {
        this.cadastroEquipamentos = cadastroEquipamentos;
        this.setLayout(null);
        botaoCadastrarEquipamento.setBounds(100, 100, 200, 50);
        botaoVisualizarEquipamentos.setBounds(100, 200, 200, 50);
        botaoConsultarEquipamento.setBounds(100, 300, 200, 50);
        botaoEquipamentosDisponiveis.setBounds(100, 400, 200, 50);
        this.add(botaoCadastrarEquipamento);
        this.add(botaoVisualizarEquipamentos);
        this.add(botaoConsultarEquipamento);
        this.add(botaoEquipamentosDisponiveis);

        botaoCadastrarEquipamento.addActionListener(e -> {
            CadastrarEquipamentos painelCadastro = new CadastrarEquipamentos(this.cadastroEquipamentos);
            painelCadastro.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(painelCadastro);
            this.revalidate();
            this.repaint();
        });

        botaoVisualizarEquipamentos.addActionListener(e -> {
            exibirPainel(new VisualizarCadastrados(this.cadastroEquipamentos, false));
        });

        botaoConsultarEquipamento.addActionListener(e -> {
            exibirPainel(new ConsultarEquipamentoCodigo(this.cadastroEquipamentos));
        });

        botaoEquipamentosDisponiveis.addActionListener(e -> {
            exibirPainel(new VisualizarCadastrados(this.cadastroEquipamentos, true));
        });
    }

    private void exibirPainel(JPanel painel) {
        painel.setBounds(0, 0, this.getWidth(), this.getHeight());
        this.removeAll();
        this.add(painel);
        this.revalidate();
        this.repaint();
    }
}
