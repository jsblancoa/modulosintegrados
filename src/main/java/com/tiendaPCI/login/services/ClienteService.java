package com.tiendaPCI.login.services;

import com.tiendaPCI.login.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {
    Cliente guardarCliente(Cliente cliente);
    List<Cliente> listarClientes();
    Optional<Cliente> buscarPorId(Long id);
    void eliminarCliente(Long id);
    Optional<Cliente> buscarPorCorreo(String correo);
}
