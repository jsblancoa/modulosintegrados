package com.tiendaPCI.login.services;

import com.tiendaPCI.login.model.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    Categoria guardarCategoria(Categoria categoria);
    List<Categoria> listarCategorias();
    Optional<Categoria> buscarPorId(Long id);
    void eliminarCategoria(Long id);
    Optional<Categoria> buscarPorNombre(String nombre);
}
