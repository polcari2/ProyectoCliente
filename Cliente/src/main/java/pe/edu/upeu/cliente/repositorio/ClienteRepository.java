package pe.edu.upeu.cliente.repositorio;

import pe.edu.upeu.cliente.modelo.Cliente;

import java.util.ArrayList;
import java.util.List;

public abstract class ClienteRepository {
    protected List<Cliente> clientes = new ArrayList<>();

    public List<Cliente> findAll() {
        return clientes;
    }
}
