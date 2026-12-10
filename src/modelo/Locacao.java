package modelo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;

public class Locacao {
    private Cliente cliente;
    private ArrayList<Equipamento> listaAlugados;
    private int dias;
    private int codigo;
    private boolean finalizada;
    private boolean confirmada;
    private LocalDate dataInicio;
    private LocalDate dataDevolucao;

    public Locacao(Cliente c, int dias, int codigo, LocalDate dataInicio){
        if (c == null) {
            throw new IllegalArgumentException("A locação deve estar associada a um cliente.");
        }
        if (dias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero.");
        }
        if (codigo <= 0) {
            throw new IllegalArgumentException("O código da locação deve ser maior que zero.");
        }
        if (dataInicio == null) {
            throw new IllegalArgumentException("A data de início não pode ser nula.");
        }
        this.cliente = c;
        this.dias = dias;
        this.dataInicio = dataInicio;
        this.dataDevolucao = null;
        this.codigo = codigo;
        this.listaAlugados = new ArrayList<>();
        this.finalizada = false;
        this.confirmada = false;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public int getDias(){
        return this.dias;
    }

    public boolean getFinalizado(){
        return this.finalizada;
    }

    public boolean getConfirmada(){
        return this.confirmada;
    }
    
    public Cliente getCliente(){
        return this.cliente;
    }

    public LocalDate getDataInicio(){
        return this.dataInicio;
    }

    public LocalDate getDataDevolucao(){
        return this.dataDevolucao;
    }

    public LocalDate getDataPrevista(){
        return this.dataInicio.plusDays(this.dias);
    }

    public ArrayList<Equipamento> getListaAlugados(){
        return new ArrayList<>(this.listaAlugados);
    }

    public void adicionarEquipamento(Equipamento e){
        if (e == null) {
            throw new IllegalArgumentException("O equipamento não pode ser nulo.");
        }
        if(this.getFinalizado() == true){
            throw new IllegalStateException("Locação já finalizada");
        }
        if(this.getConfirmada() == true){
            throw new IllegalStateException("Locação já está confirmado");
        }
        if(e.estaDisponivel() == false){
            throw new IllegalStateException("Equipamento não esta disponivel");
        }
        for(Equipamento equipamentoAlugado : listaAlugados){
            if(equipamentoAlugado.getCodigo() == e.getCodigo()){
                throw new IllegalArgumentException("Há um equipamento com mesmo codigo já alugado");
            }
        }
        this.listaAlugados.add(e);
    }

    public void confirmarLocacao(){
        if(this.getConfirmada() == true){
            throw new IllegalStateException("A locação já está confirmada");
        }
        if(listaAlugados.isEmpty() == true){
            throw new IllegalStateException("A lista está vazia");
        }
        for(Equipamento equipamentosAlugados : listaAlugados){
            if(equipamentosAlugados.estaDisponivel() == false){
                throw new IllegalStateException("Equipamento já alugado");
            }
        }
        for(Equipamento equipamentosAlugados : listaAlugados){
            equipamentosAlugados.alugar();
        }
        this.confirmada = true;
    }

    public void devolverEquipamento(LocalDate dataDevolucao){
        if(this.getConfirmada() == false){
            throw new IllegalStateException("Locação não está confirmada");
        }
        if(this.getFinalizado() == true){
            throw new IllegalStateException("Locação já está finalizada");
        }
        if(dataDevolucao == null){
            throw new IllegalArgumentException("Data nula");
        }
        if(dataDevolucao.isBefore(this.dataInicio) == true){
            throw new IllegalArgumentException("Data anterior a data de inicio");
        }
        for (Equipamento equipamento : listaAlugados) {
            if (equipamento.estaDisponivel()) {
                throw new IllegalStateException(
                    "O equipamento " + equipamento.getCodigo() + " já está disponível."
                );
            }
        }
        for(Equipamento equipamentosAlugados : listaAlugados){
            equipamentosAlugados.devolver();
        }
        this.dataDevolucao = dataDevolucao;
        this.finalizada = true;

    }

    public double calcularValorTotal(){
        double total = 0;
        for(Equipamento equipamentoAlugado : listaAlugados){
            total = equipamentoAlugado.valorAluguel(this.getDias()) + total; 
        }
        return total;
    }

    public long calcularDiasAtraso(){
        if(this.dataDevolucao == null){
            return 0;
        }
        long diferenca = ChronoUnit.DAYS.between(this.getDataPrevista(), this.dataDevolucao);
        if(diferenca<0){
            return 0;
        }
        return diferenca;
    }

    public double calcularMulta(){
        return this.calcularDiasAtraso() * 50;
    }
}
