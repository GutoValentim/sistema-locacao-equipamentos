package servico;

import java.util.ArrayList;
import java.util.Comparator;

import modelo.Equipamento;
import modelo.Iluminacao;
import modelo.Projecao;
import modelo.Som;

public class CadastroEquipamentos {
    private ArrayList<Equipamento> listaEquipamentos;
    
    public CadastroEquipamentos(){
        this.listaEquipamentos = new ArrayList<>();
    }

    public void cadastrarEquipamento(Equipamento e){
        if (e == null) {
            throw new IllegalArgumentException("O equipamento não pode ser nulo.");
        }
        for(Equipamento equipamentoCadastrado : listaEquipamentos){
            if(e.getCodigo() == equipamentoCadastrado.getCodigo()){
                throw new IllegalArgumentException("Equipamento possui mesmo codigo que outro já cadastrado");
            }
        }
        this.listaEquipamentos.add(e);
    }

    public Som cadastrarSom(
        int codigo,
        String descricao,
        double valorDiaria,
        int potencia,
        int quantidadeCanais
    ) {
        Som equipamento = new Som(codigo, descricao, valorDiaria, potencia, quantidadeCanais);
        cadastrarEquipamento(equipamento);
        return equipamento;
    }

    public Iluminacao cadastrarIluminacao(
        int codigo,
        String descricao,
        double valorDiaria,
        String tipo,
        int potencia
    ) {
        Iluminacao equipamento = new Iluminacao(codigo, descricao, valorDiaria, tipo, potencia);
        cadastrarEquipamento(equipamento);
        return equipamento;
    }

    public Projecao cadastrarProjecao(
        int codigo,
        String descricao,
        double valorDiaria,
        String resolucao,
        int luminosidade
    ) {
        Projecao equipamento = new Projecao(
            codigo,
            descricao,
            valorDiaria,
            resolucao,
            luminosidade
        );
        cadastrarEquipamento(equipamento);
        return equipamento;
    }

    public Equipamento buscarEquipamento(int codigo){
        for(Equipamento equipamentoCadastrado : listaEquipamentos){
            if(equipamentoCadastrado.getCodigo() == codigo){
                return equipamentoCadastrado;
            }
        }
        return null;
    }

    public ArrayList<Equipamento> listarEquipamentos(){
        ArrayList<Equipamento> equipamentosOrdenados = new ArrayList<>(listaEquipamentos);
        equipamentosOrdenados.sort(Comparator.comparingInt(Equipamento::getCodigo));
        return equipamentosOrdenados;
    }

    public ArrayList<Equipamento> listarEquipamentosDisponiveis(){
        ArrayList<Equipamento> listaDisponiveis = new ArrayList<>();
        for(Equipamento equipamento : listarEquipamentos()){
            if(equipamento.estaDisponivel()){
                listaDisponiveis.add(equipamento);
            }
        }
        return listaDisponiveis;
    }

    public ArrayList<Equipamento> listaEquipamentosDisponiveis(){
        return listarEquipamentosDisponiveis();
    }
}
