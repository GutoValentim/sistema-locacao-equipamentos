package modelo;

public class Som extends Equipamento {
    private int potencia;
    private int qntCanais;

    public Som(int codigo, String descricao, double valorDiaria, int potencia, int qntCanais){
        super(codigo, descricao, valorDiaria);
        this.potencia = potencia;
        this.qntCanais = qntCanais;
    }

    public int getPotencia(){
        return this.potencia;
    }

    public int getQntCanais(){
        return this.qntCanais;
    }

    @Override 
    public double valorAluguel(int dias){
        return this.getValorDiaria() * dias;
    }
}
