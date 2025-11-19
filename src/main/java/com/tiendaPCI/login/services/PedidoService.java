package com.tiendaPCI.login.services;

import java.util.List;
import java.util.Optional;
import com.tiendaPCI.login.model.Pedido;

public interface PedidoService {
    List<Pedido> findAll();
    Optional<Pedido> findById(Long id);
    Pedido save(Pedido pedido);
    void deleteById(Long id);
    Pedido update(Pedido pedido);
}
