package modelo;

public class Projecao extends Equipamento{
    private String resolucao;
    private int luminosidade;

    public Projecao(int codigo, String descricao, double valorDiaria, String resolucao, int luminosidade){
        super(codigo, descricao, valorDiaria);
        if (resolucao == null || resolucao.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a resolução.");
        }
        if (luminosidade <= 0) {
            throw new IllegalArgumentException("A luminosidade deve ser maior que zero.");
        }
        String resolucaoInformada = resolucao.trim();
        if ("HD".equalsIgnoreCase(resolucaoInformada)) {
            this.resolucao = "HD";
        } else if ("Full HD".equalsIgnoreCase(resolucaoInformada)) {
            this.resolucao = "Full HD";
        } else if ("4K".equalsIgnoreCase(resolucaoInformada)) {
            this.resolucao = "4K";
        } else {
            throw new IllegalArgumentException("Resolução inválida.");
        }
        this.luminosidade = luminosidade;
    }

    public String getResolucao(){
        return this.resolucao;
    }

    public int getLuminosidade(){
        return this.luminosidade;
    }

    @Override
    public String getClassificacao() {
        return "Projeção";
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Resolução: " + resolucao + "; luminosidade: " + luminosidade + " lúmens";
    }

    @Override 
    public double valorAluguel(int dias){
        if(dias < 5){
            return  this.getValorDiaria() * dias;
        }
        return (this.getValorDiaria() * dias) - (this.getValorDiaria() * dias * 0.1);
    }
}
