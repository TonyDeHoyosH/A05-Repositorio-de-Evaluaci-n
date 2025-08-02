package org.alilopez.service;

import org.alilopez.model.Producto;
import org.alilopez.repository.ProductoRepository;

import java.sql.SQLException;
import java.util.List;

public class ProductoService {
    private final ProductoRepository productoRepo;
    public ProductoService(ProductoRepository productoRepo) {
        this.productoRepo = productoRepo;
    }
    public List<Producto> getAllProductos() throws SQLException {
        return productoRepo.findAll();
    }

    public void createProducto(Producto producto) throws SQLException {
        // Podrías validar aquí si el email ya existe, etc.
        productoRepo.save(producto);
    }
}
