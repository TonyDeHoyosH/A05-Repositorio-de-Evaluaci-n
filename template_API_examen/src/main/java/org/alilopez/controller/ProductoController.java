package org.alilopez.controller;

import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import org.alilopez.model.Producto;
import org.alilopez.service.ProductoService;

import java.sql.SQLException;
import java.util.List;

public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    public void getAll(Context ctx) {
        try {
            List<Producto> productos = productoService.getAllProductos();
            ctx.json(productos);
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener productos");
        }
    }


    public void create(Context ctx) {
        try {
            Producto producto = ctx.bodyAsClass(Producto.class);
            productoService.createProducto(producto);
            ctx.status(201).result("Producto creado");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            ctx.status(400).result("Error al crear producto");
        }
    }
}
