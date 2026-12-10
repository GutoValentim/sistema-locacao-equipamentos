package servico;
import java.util.ArrayList;
import modelo.Cliente;

public class CadastroClientes {
    private ArrayList<Cliente> listaClientes;

    public CadastroClientes(){
        this.listaClientes = new ArrayList<>();
    }

    public void cadastrarCliente(Cliente c){
        for(Cliente clientesCadastrados : listaClientes){
            if(clientesCadastrados.getIdentificacao() == c.getIdentificacao()){
                throw new IllegalArgumentException("Cliente possui número de identificação igual a um cliente já cadastrado");
            }
        }
        this.listaClientes.add(c);
    }

    public Cliente buscarCliente(int identificacao){
        for(Cliente clienteCadastrados : listaClientes){
            if(clienteCadastrados.getIdentificacao() == identificacao){
                return clienteCadastrados;
            }
        }
        return null;
    }

    public ArrayList<Cliente> listarClientes(){
        return new ArrayList<>(this.listaClientes);
    }

    
}
