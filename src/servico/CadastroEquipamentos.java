package servico;
import java.util.ArrayList;
import modelo.Equipamento;

public class CadastroEquipamentos {
    private ArrayList<Equipamento> listaEquipamentos;
    
    public CadastroEquipamentos(){
        this.listaEquipamentos = new ArrayList<>();
    }

    public void cadastrarEquipamento(Equipamento e){
        for(Equipamento equipamentoCadastrado : listaEquipamentos){
            if(e.getCodigo() == equipamentoCadastrado.getCodigo()){
                throw new IllegalArgumentException("Equipamento possui mesmo codigo que outro já cadastrado");
            }
        }
        this.listaEquipamentos.add(e);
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
        return new ArrayList<>(this.listaEquipamentos);
    }

    public ArrayList<Equipamento> listaEquipamentosDisponiveis(){
        ArrayList<Equipamento> listaDisponiveis = new ArrayList<Equipamento>();
        for(Equipamento equipamentoCadastrado : listaEquipamentos){
            if(equipamentoCadastrado.estaDisponivel() == true){
                listaDisponiveis.add(equipamentoCadastrado);
            }
        }
        return listaDisponiveis;
    }
}
