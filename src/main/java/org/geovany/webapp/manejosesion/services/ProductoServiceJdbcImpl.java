/*
 * Estudiante: Geovany
 * Clase: ProductoServiceJdbcImpl
 * Descripción: Servicio que contiene la lógica de negocio para trabajar con los datos del modelo.
 */

package org.geovany.webapp.manejosesion.services;

import org.geovany.webapp.manejosesion.models.Categoria;
import org.geovany.webapp.manejosesion.models.Producto;
import org.geovany.webapp.manejosesion.repositorio.CategoriaRepositoryJdbcImplement;
import org.geovany.webapp.manejosesion.repositorio.ProductoRepositoryJdbcImplment;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductoServiceJdbcImpl implements ProductoService {

    private final ProductoRepositoryJdbcImplment productoRepository;
    private final CategoriaRepositoryJdbcImplement categoriaRepository;

    // Constructor: recibe conexión PostgreSQL y crea ambos repositorios
    public ProductoServiceJdbcImpl(Connection connection) {
        this.productoRepository = new ProductoRepositoryJdbcImplment(connection);
        this.categoriaRepository = new CategoriaRepositoryJdbcImplement(connection);
    }

    @Override
    public List<Producto> listar() {
        try {
            return productoRepository.listar();
        } catch (SQLException e) {
            throw new ServiceJbdcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public Optional<Producto> porId(Long id) {
        try {
            return Optional.ofNullable(productoRepository.porId(id));
        } catch (SQLException e) {
            throw new ServiceJbdcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public List<Categoria> listarCategoria() {
        try {
            return categoriaRepository.listar();
        } catch (SQLException e) {
            throw new ServiceJbdcException(e.getMessage(), e);
        }
    }
}
