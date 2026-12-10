package interfaceGrafica.Janelas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import interfaceGrafica.Janelas.JanelaCliente.PainelCliente;
import interfaceGrafica.Janelas.JanelaEquipamentos.PainelEquipamentos;
import interfaceGrafica.Janelas.JanelaLocacao.PainelLocacao;
import modelo.Cliente;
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
        carregarDadosDemonstracao();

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


    private void carregarDadosDemonstracao() {
        // Evita duplicar os registros caso o método seja chamado novamente.
        if (!cadastroClientes.listarClientes().isEmpty()
            || !cadastroEquipamentos.listarEquipamentos().isEmpty()
            || !cadastroLocacoes.listarLocacoes().isEmpty()) {
            return;
        }

        // Clientes de demonstração.
        cadastroClientes.cadastrarCliente(
            new Cliente(1001, "Ana Souza", "(34) 99999-1001", "ana.souza@email.com")
        );
        cadastroClientes.cadastrarCliente(
            new Cliente(1002, "Bruno Lima", "(34) 99999-1002", "bruno.lima@email.com")
        );
        cadastroClientes.cadastrarCliente(
            new Cliente(1003, "Carla Mendes", "(34) 99999-1003", "carla.mendes@email.com")
        );

        // Equipamentos: pelo menos um de cada categoria e um equipamento extra disponível.
        cadastroEquipamentos.cadastrarSom(
            2001, "Sistema de som profissional", 180.00, 1200, 8
        );
        cadastroEquipamentos.cadastrarIluminacao(
            2002, "Kit de iluminação LED", 120.00, "LED", 600
        );
        cadastroEquipamentos.cadastrarProjecao(
            2003, "Projetor Full HD", 250.00, "Full HD", 3500
        );
        cadastroEquipamentos.cadastrarSom(
            2004, "Caixa amplificada portátil", 90.00, 300, 4
        );

        // Histórico finalizado: início há seis dias, contrato de três dias e devolução hoje.
        // Isso gera três dias de atraso e permite demonstrar o cálculo da multa.
        modelo.Locacao locacaoFinalizada = cadastroLocacoes.cadastrarLocacao(
            1001,
            3,
            List.of(2001),
            LocalDate.now().minusDays(6)
        );
        cadastroLocacoes.devolverLocacoes(
            List.of(locacaoFinalizada.getCodigo()),
            LocalDate.now()
        );

        // Locação ativa com dois equipamentos, para demonstrar uma locação múltipla.
        cadastroLocacoes.cadastrarLocacao(
            1002,
            5,
            List.of(2001, 2002),
            LocalDate.now().minusDays(1)
        );

        // Segunda locação ativa, com equipamento de projeção.
        cadastroLocacoes.cadastrarLocacao(
            1003,
            2,
            List.of(2003),
            LocalDate.now()
        );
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
