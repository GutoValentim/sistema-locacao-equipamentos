package interfaceGrafica.Janelas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayDeque;
import java.util.Deque;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import interfaceGrafica.Janelas.JanelaCliente.PainelCliente;
import interfaceGrafica.Janelas.JanelaEquipamentos.PainelEquipamentos;
import interfaceGrafica.Janelas.JanelaLocacao.PainelLocacao;
import servico.CadastroClientes;
import servico.CadastroEquipamentos;
import servico.CadastroLocacoes;

/* 
    A Janela Principal precisa de:
        - Botão que leva para área de clientes:
            - Botão para cadastrar cliente
            - Botão para visualizar clientes
        - Botão que leva para área de equipamentos:
            - Botão para cadastrar equipamento
            - Botão para visualizar equipamentos cadastrados
            - Consultar equipamento por código
            - Listar equipamentos disponíveis para locação
        - Botão que leva para área de locações:
            - Botão para cadastrar locação
            - Botão para visualizar locações (histórico de locações)
            - Devolução de equipamento (registrar devolução)
*/
public class JanelaPrincipal extends JFrame {
    private final CadastroClientes cadastroClientes = new CadastroClientes();
    private final CadastroEquipamentos cadastroEquipamentos = new CadastroEquipamentos();
    private final CadastroLocacoes cadastroLocacoes =
        new CadastroLocacoes(cadastroClientes, cadastroEquipamentos);
    private final JPanel painelInicial = new JPanel();
    private final JPanel painelPrincipal = new JPanel(new BorderLayout());
    private final JPanel painelConteudo = new JPanel(new BorderLayout());
    private final JPanel barraNavegacao = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final Deque<JPanel> historicoPaineis = new ArrayDeque<>();
    private final JLabel rotuloTitulo = new JLabel("Home - Sistema de Locação de Equipamentos");
    private final JButton botaoCliente = new JButton("Área de Clientes");
    private final JButton botaoEquipamento = new JButton("Área de Equipamentos");
    private final JButton botaoLocacao = new JButton("Área de Locações");
    private final JButton botaoVoltar = new JButton("Voltar");
    private JPanel painelAtual;

    public JanelaPrincipal() {
        this.setTitle("Sistema de Locação de Equipamentos");
        this.setSize(1000, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        painelInicial.setLayout(null);
        rotuloTitulo.setBounds(365, 50, 400, 30);
        botaoCliente.setBounds(400, 200, 200, 50);
        botaoEquipamento.setBounds(400, 300, 200, 50);
        botaoLocacao.setBounds(400, 400, 200, 50);

        painelInicial.add(rotuloTitulo);
        painelInicial.add(botaoCliente);
        painelInicial.add(botaoEquipamento);
        painelInicial.add(botaoLocacao);

        barraNavegacao.add(botaoVoltar);
        painelPrincipal.add(barraNavegacao, BorderLayout.NORTH);
        painelPrincipal.add(painelConteudo, BorderLayout.CENTER);
        this.setContentPane(painelPrincipal);

        painelAtual = painelInicial;
        exibirPainel(painelInicial);

        botaoCliente.addActionListener(e -> {
            navegarPara(new PainelCliente(cadastroClientes));
        });

        botaoEquipamento.addActionListener(e -> {
            navegarPara(new PainelEquipamentos(cadastroEquipamentos));
        });

        botaoLocacao.addActionListener(e -> {
            navegarPara(new PainelLocacao(
                cadastroClientes,
                cadastroLocacoes
            ));
        });

        botaoVoltar.addActionListener(e -> voltar());

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void navegarPara(JPanel novoPainel) {
        historicoPaineis.push(painelAtual);
        exibirPainel(novoPainel);
    }

    private void voltar() {
        if (!historicoPaineis.isEmpty()) {
            exibirPainel(historicoPaineis.pop());
        }
    }

    private void exibirPainel(JPanel novoPainel) {
        painelConteudo.removeAll();
        painelAtual = novoPainel;
        painelConteudo.add(novoPainel, BorderLayout.CENTER);
        botaoVoltar.setEnabled(!historicoPaineis.isEmpty());
        painelConteudo.revalidate();
        painelConteudo.repaint();
    }
}
