package interfaceGrafica.Janelas;

import javax.swing.JFrame;
import javax.swing.JPanel;

import interfaceGrafica.Janelas.JanelaCliente.PainelCliente;

import javax.swing.JButton;
import javax.swing.JLabel;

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
    private final JPanel painel = new JPanel();
    private final JLabel rotuloTitulo = new JLabel("Home - Sistema de Locação de Equipamentos");
    private final JButton botaoCliente = new JButton("Área de Clientes");
    private final JButton botaoEquipamento = new JButton("Área de Equipamentos");
    private final JButton botaoLocacao = new JButton("Área de Locações");

    private final JButton botaoVoltar = new JButton("Voltar");

    public JanelaPrincipal() {
        this.setTitle("Sistema de Locação de Equipamentos");
        this.setSize(1000, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

        painel.setLayout(null);
        rotuloTitulo.setBounds(365, 50, 400, 30);
        botaoCliente.setBounds(400, 200, 200, 50);
        botaoEquipamento.setBounds(400, 300, 200, 50);
        botaoLocacao.setBounds(400, 400, 200, 50);

        botaoVoltar.setBounds(400, 500, 200, 50);

        painel.add(rotuloTitulo);
        painel.add(botaoCliente);
        painel.add(botaoEquipamento);
        painel.add(botaoLocacao);
        
        painel.add(botaoVoltar);

        this.add(painel);

        botaoCliente.addActionListener(e -> {
            PainelCliente painelCliente = new PainelCliente();
            this.setContentPane(painelCliente);
            this.revalidate();
        });
    }
}
