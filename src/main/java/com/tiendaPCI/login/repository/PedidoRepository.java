package com.tiendaPCI.login.repository;

import com.tiendaPCI.login.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByClienteId(Long idCliente);

    List<Pedido> findByProductoIdProducto(Long idProducto);
}