package pe.edu.upeu.cliente.servicio;

import pe.edu.upeu.cliente.modelo.Cliente;

import java.util.List;

public interface ClienteServicioI {
    void save(Cliente participante);
    List<Cliente> findAll();
    Cliente update(Cliente participante, int index);
    void delete(int index);

    Cliente findById(int index);

}
