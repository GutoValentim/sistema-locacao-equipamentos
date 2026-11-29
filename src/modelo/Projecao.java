package modelo;

public class Projecao extends Equipamento{
    private String resolucao;
    private int luminosidade;

    public Projecao(int codigo, String descricao, double valorDiaria, String resolucao, int luminosidade){
        super(codigo, descricao, valorDiaria);
        this.resolucao = resolucao;
        this.luminosidade = luminosidade;
    }

    public String getResolucao(){
        return this.resolucao;
    }

    public int getLuminosidade(){
        return this.luminosidade;
    }

    @Override 
    public double valorAluguel(int dias){
        if(dias < 5){
            return  this.getValorDiaria() * dias;
        }
        return (this.getValorDiaria() * dias) - (this.getValorDiaria() * dias * 0.1);
    }
}
