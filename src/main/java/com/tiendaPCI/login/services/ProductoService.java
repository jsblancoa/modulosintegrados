package com.tiendaPCI.login.service;

import com.tiendaPCI.login.model.Producto;
import java.util.List;
import java.util.Optional;


//Configuracion de productos para consultas del cliente

public interface ProductoService {
    Producto guardarProducto(Producto producto);
    List<Producto> listarProductos();
    Optional<Producto> buscarPorId(Long id);
    Producto actualizarProducto(Long id, Producto producto);
    boolean eliminarProducto(Long id);
    List<Producto> buscarPorCategoria(String categoria);
    List<Producto> buscarPorNombre(String nombre);
}