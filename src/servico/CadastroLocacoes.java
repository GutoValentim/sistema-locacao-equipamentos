package servico;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import modelo.Cliente;
import modelo.Equipamento;
import modelo.Locacao;

public class CadastroLocacoes {
    private final ArrayList<Locacao> listaLocacao;
    private final CadastroClientes cadastroClientes;
    private final CadastroEquipamentos cadastroEquipamentos;

    public CadastroLocacoes(
        CadastroClientes cadastroClientes,
        CadastroEquipamentos cadastroEquipamentos
    ) {
        this.cadastroClientes = cadastroClientes;
        this.cadastroEquipamentos = cadastroEquipamentos;
        this.listaLocacao = new ArrayList<>();
    }

    public Locacao cadastrarLocacao(int identificacaoCliente, int dias, List<Integer> codigosEquipamentos) {
        return cadastrarLocacao(identificacaoCliente, dias, codigosEquipamentos, LocalDate.now());
    }

    // Sobrecarga que permite registrar uma data de início específica.
    // A versão sem data continua usando a data atual.
    public Locacao cadastrarLocacao(
        int identificacaoCliente,
        int dias,
        List<Integer> codigosEquipamentos,
        LocalDate dataInicio
    ) {
        if (dias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero.");
        }
        if (dataInicio == null) {
            throw new IllegalArgumentException("A data de início não pode ser nula.");
        }
        if (codigosEquipamentos == null || codigosEquipamentos.isEmpty()) {
            throw new IllegalArgumentException("A locação deve conter ao menos um equipamento.");
        }

        Cliente cliente = cadastroClientes.buscarCliente(identificacaoCliente);
        if (cliente == null) {
            throw new IllegalArgumentException(
                "Não existe usuário cadastrado com o ID " + identificacaoCliente + "."
            );
        }

        List<Equipamento> equipamentos = new ArrayList<>();
        Set<Integer> codigosVerificados = new HashSet<>();
        for (Integer codigo : codigosEquipamentos) {
            if (codigo == null || codigo <= 0) {
                throw new IllegalArgumentException("Os códigos dos equipamentos devem ser positivos.");
            }
            if (!codigosVerificados.add(codigo)) {
                throw new IllegalArgumentException(
                    "O equipamento de código " + codigo + " foi informado mais de uma vez."
                );
            }

            Equipamento equipamento = cadastroEquipamentos.buscarEquipamento(codigo);
            if (equipamento == null) {
                throw new IllegalArgumentException(
                    "Não existe equipamento cadastrado com o código " + codigo + "."
                );
            }
            if (!equipamento.estaDisponivel()) {
                throw new IllegalStateException(
                    "O equipamento de código " + codigo + " não está disponível."
                );
            }
            equipamentos.add(equipamento);
        }

        int codigoLocacao = gerarCodigoLocacao();
        Locacao locacao = new Locacao(cliente, dias, codigoLocacao, dataInicio);
        for (Equipamento equipamento : equipamentos) {
            locacao.adicionarEquipamento(equipamento);
        }
        registrarLocacao(locacao);
        return locacao;
    }

    private void registrarLocacao(Locacao locacao) {
        if (locacao == null) {
            throw new IllegalArgumentException("A locação não pode ser nula.");
        }
        if (buscarLocacao(locacao.getCodigo()) != null) {
            throw new IllegalArgumentException("Há uma locação com o mesmo código.");
        }
        locacao.confirmarLocacao();
        listaLocacao.add(locacao);
    }

    public Locacao buscarLocacao(int codigo) {
        for (Locacao locacao : listaLocacao) {
            if (locacao.getCodigo() == codigo) {
                return locacao;
            }
        }
        return null;
    }

    public ArrayList<Locacao> listarLocacoes() {
        return new ArrayList<>(listaLocacao);
    }

    public ArrayList<Locacao> listarLocacoesAtivas() {
        ArrayList<Locacao> locacoesAtivas = new ArrayList<>();
        for (Locacao locacao : listaLocacao) {
            if (locacao.getConfirmada() && !locacao.getFinalizado()) {
                locacoesAtivas.add(locacao);
            }
        }
        return locacoesAtivas;
    }

    public ArrayList<Locacao> historicoCliente(int identificacaoCliente) {
        if (cadastroClientes.buscarCliente(identificacaoCliente) == null) {
            throw new IllegalArgumentException(
                "Não existe usuário cadastrado com o ID " + identificacaoCliente + "."
            );
        }

        ArrayList<Locacao> historico = new ArrayList<>();
        for (Locacao locacao : listaLocacao) {
            if (locacao.getCliente().getIdentificacao() == identificacaoCliente) {
                historico.add(locacao);
            }
        }
        return historico;
    }

    public ArrayList<Locacao> devolverLocacoes(List<Integer> codigosLocacoes, LocalDate dataDevolucao) {
        if (codigosLocacoes == null || codigosLocacoes.isEmpty()) {
            throw new IllegalArgumentException("Selecione ao menos uma locação para devolver.");
        }
        if (dataDevolucao == null) {
            throw new IllegalArgumentException("A data de devolução não pode ser nula.");
        }

        ArrayList<Locacao> locacoesSelecionadas = new ArrayList<>();
        Set<Integer> codigosVerificados = new HashSet<>();
        for (Integer codigo : codigosLocacoes) {
            if (codigo == null || !codigosVerificados.add(codigo)) {
                throw new IllegalArgumentException("A seleção contém códigos de locação inválidos ou repetidos.");
            }

            Locacao locacao = buscarLocacao(codigo);
            if (locacao == null || !locacao.getConfirmada() || locacao.getFinalizado()) {
                throw new IllegalStateException(
                    "A locação " + codigo + " não existe ou não está ativa."
                );
            }
            if (dataDevolucao.isBefore(locacao.getDataInicio())) {
                throw new IllegalArgumentException(
                    "A data de devolução é anterior ao início da locação " + codigo + "."
                );
            }
            for (Equipamento equipamento : locacao.getListaAlugados()) {
                if (equipamento.estaDisponivel()) {
                    throw new IllegalStateException(
                        "O equipamento " + equipamento.getCodigo()
                            + " já consta como disponível."
                    );
                }
            }
            locacoesSelecionadas.add(locacao);
        }

        for (Locacao locacao : locacoesSelecionadas) {
            locacao.devolverEquipamento(dataDevolucao);
        }
        return locacoesSelecionadas;
    }

    private int gerarCodigoLocacao() {
        int codigo;
        do {
            codigo = ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
        } while (buscarLocacao(codigo) != null);
        return codigo;
    }
}
