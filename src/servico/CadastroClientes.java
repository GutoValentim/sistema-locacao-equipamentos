package servico;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import modelo.Cliente;

public class CadastroClientes {
    private ArrayList<Cliente> listaClientes;

    public CadastroClientes(){
        this.listaClientes = new ArrayList<>();
    }

    public Cliente cadastrarCliente(String nome, String telefone, String email) {
        if (nome == null || nome.trim().isEmpty()
            || telefone == null || telefone.trim().isEmpty()
            || email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome, telefone e email são obrigatórios.");
        }

        int identificacao;
        do {
            identificacao = ThreadLocalRandom.current().nextInt(1000, 10000);
        } while (buscarCliente(identificacao) != null);

        return cadastrarCliente(new Cliente(
            identificacao,
            nome.trim(),
            telefone.trim(),
            email.trim()
        ));
    }

    public Cliente cadastrarCliente(Cliente c){
        if (c == null) {
            throw new IllegalArgumentException("O cliente não pode ser nulo.");
        }
        for(Cliente clientesCadastrados : listaClientes){
            if(clientesCadastrados.getIdentificacao() == c.getIdentificacao()){
                throw new IllegalArgumentException("Cliente possui número de identificação igual a um cliente já cadastrado");
            }
        }
        this.listaClientes.add(c);
        return c;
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
