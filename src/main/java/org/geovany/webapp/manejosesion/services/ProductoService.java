package org.geovany.webapp.manejosesion.services;

import org.geovany.webapp.manejosesion.models.Categoria;
import org.geovany.webapp.manejosesion.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {

    // Lista todos los productos
    List<Producto> listar();

    // Busca producto
    Optional<Producto> porId(Long id);

    // 🔹 NUEVO: lista todas las categorías
    List<Categoria> listarCategoria();
}
