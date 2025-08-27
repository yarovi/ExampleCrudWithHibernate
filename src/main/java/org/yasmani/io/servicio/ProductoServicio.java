package org.yasmani.io.servicio;

import org.yasmani.io.dao.ProductoDAO;
import org.yasmani.io.entity.Producto;

import java.util.logging.Logger;

public class ProductoServicio {
    Logger log = Logger.getLogger(ProductoServicio.class.getName());
    ProductoDAO productoDAO = new ProductoDAO();

    public void iniciarServicio() {
        // Aquí puedes agregar lógica adicional si es necesario
        log.info("Servicio de Producto iniciado.");

        //Crear
        productoDAO.crear(new Producto("Laptop", 1200.00));
        productoDAO.crear(new Producto("Smartphone", 800.00));

        //listar
        log.info("Lista de productos:");
        productoDAO.listar().forEach(producto -> log.info(producto.toString()));

        //leer
        Producto producto = productoDAO.leer(1L);
        if (producto != null) {
            log.info("Producto leído: " + producto);
        } else {
            log.warning("Producto con ID 1 no encontrado.");
        }

        //Actualizar
        if (producto != null) {
            producto.setPrecio(1100.00);
            productoDAO.actualizar(producto);
            log.info("Producto actualizado: " + productoDAO.leer(1L));
        }

        //Eliminar
        productoDAO.eliminar(2L);
        log.info("Producto con ID 2 eliminado.");
        productoDAO.listar().forEach(System.out::println);
    }
}
