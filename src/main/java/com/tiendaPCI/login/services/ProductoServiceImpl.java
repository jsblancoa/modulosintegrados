package com.tiendaPCI.login.service;

import com.tiendaPCI.login.model.Producto;
import com.tiendaPCI.login.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tiendaPCI.login.model.Producto;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository repo;

    @Override
    public Producto guardarProducto(Producto producto) {
        return repo.save(producto);
    }

    @Override
    public List<Producto> listarProductos() {
        return repo.findAll();
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Producto actualizarProducto(Long id, Producto producto) {
        return repo.findById(id).map(p -> {
            p.setNombre(producto.getNombre());
            p.setDescripcion(producto.getDescripcion());
            p.setPrecio(producto.getPrecio());
            p.setStock(producto.getStock());
            p.setCategoria(producto.getCategoria());
            p.setMarca(producto.getMarca());
            p.setImagenUrl(producto.getImagenUrl());
            return repo.save(p);
        }).orElse(null);
    }

    @Override
    public boolean eliminarProducto(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Producto> buscarPorCategoria(String categoria) {
        return repo.findByCategoria(categoria);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        return repo.findByNombreContainingIgnoreCase(nombre);
    }
}