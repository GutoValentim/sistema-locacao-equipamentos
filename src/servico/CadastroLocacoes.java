package servico;
import modelo.Locacao;
import java.util.ArrayList;

public class CadastroLocacoes {
    private ArrayList<Locacao> listaLocacao;

    public CadastroLocacoes(){
        this.listaLocacao = new ArrayList<>();
    }

    public void cadastrarLocacao(Locacao l){
        for(Locacao locacaoFeita : listaLocacao){
            if(locacaoFeita.getCodigo() == l.getCodigo()){
                throw new IllegalArgumentException("Há uma locação com mesmo codigo");
            }
        }
        l.confirmarLocacao();
        this.listaLocacao.add(l);
    }

    public Locacao buscarLocacao(int codigo){
        for(Locacao locacaoFeita : listaLocacao){
            if(locacaoFeita.getCodigo() == codigo){
                return locacaoFeita;
            }
        }
        return null;
    }
    
    public ArrayList<Locacao> listarLocacoes(){
        return new ArrayList<>(this.listaLocacao);
    }

    public ArrayList<Locacao> listarLocacoesAtivas(){
        ArrayList<Locacao> listaAtivas = new ArrayList<>();
        for(Locacao locacaoFeita : listaLocacao){
            if (locacaoFeita.getConfirmada() == true && locacaoFeita.getFinalizado() == false){
                listaAtivas.add(locacaoFeita);
            }
        }
        return listaAtivas;
    }

    public ArrayList<Locacao> historicoCliente(int codigo){
        ArrayList<Locacao> historico = new ArrayList<>();
        for(Locacao locacaoFeita : listaLocacao){
            if(locacaoFeita.getCliente().getIdentificacao() == codigo){
                historico.add(locacaoFeita);
            }
        }
        return historico;
    }
}
