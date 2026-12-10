package interfaceGrafica.Janelas.JanelaLocacao;

import javax.swing.JButton;
import javax.swing.JPanel;

import servico.CadastroClientes;
import servico.CadastroLocacoes;


/*
    - Painel para locação de equipamentos.
        - Botão para área de cadastro de locação
        - Botão para área de visualização de locação
        - Botão para área de devolução de locação
*/

public class PainelLocacao extends JPanel{
    private final CadastroClientes cadastroClientes;
    private final CadastroLocacoes cadastroLocacoes;
    JButton botaoCadastrarLocacao = new JButton("Cadastrar Locação de Equipamentos");
    JButton botaoVisualizarLocacoes = new JButton("Visualizar Locações");
    JButton botaoDevolução = new JButton("Devolver Equipamento");

    public PainelLocacao(
        CadastroClientes cadastroClientes,
        CadastroLocacoes cadastroLocacoes
    ) {
        this.cadastroClientes = cadastroClientes;
        this.cadastroLocacoes = cadastroLocacoes;
        this.setLayout(null);
        botaoCadastrarLocacao.setBounds(100, 100, 200, 50);
        botaoVisualizarLocacoes.setBounds(100, 200, 200, 50);
        botaoDevolução.setBounds(100, 300, 200, 50);
        this.add(botaoCadastrarLocacao);
        this.add(botaoVisualizarLocacoes);
        this.add(botaoDevolução);

        botaoCadastrarLocacao.addActionListener(e -> {
            PainelCadastrarLocacao cadastrarLocacao = new PainelCadastrarLocacao(
                this.cadastroClientes,
                this.cadastroLocacoes
            );
            cadastrarLocacao.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(cadastrarLocacao);
            this.revalidate();
            this.repaint();
        });

        botaoVisualizarLocacoes.addActionListener(e -> {
            PainelVisualizarLocacoes visualizarLocacoes =
                new PainelVisualizarLocacoes(this.cadastroLocacoes);
            visualizarLocacoes.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(visualizarLocacoes);
            this.revalidate();
            this.repaint();
        });

        botaoDevolução.addActionListener(e -> {
            PainelDevolverEquipamento devolucao =
                new PainelDevolverEquipamento(this.cadastroLocacoes);
            devolucao.setBounds(0, 0, this.getWidth(), this.getHeight());
            this.removeAll();
            this.add(devolucao);
            this.revalidate();
            this.repaint();
        });

    }
}
