package org.alilopez.routes;

import io.javalin.Javalin;
import org.alilopez.controller.ProductoController;

public class ProductoRoutes {
    private final ProductoController productoController;
    public ProductoRoutes(ProductoController productoController) {
        this.productoController = productoController;
    }
    public void register(Javalin app) {
        app.get("/productoss", productoController::getAll);
        app.post("/productoss", productoController::create);
        // Ejemplo de más rutas:
        // app.put("/users/:id", userController::update);
        // app.delete("/users/:id", userController::delete);
    }
}
