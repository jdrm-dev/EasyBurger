package com.easyburger.controllerTest;

import com.easyburger.easyburger_web.EasyburgerWebApplication;
import com.easyburger.easyburger_web.controlador.ProductoController;
import com.easyburger.easyburger_web.modelo.Producto;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = EasyburgerWebApplication.class)
public class ProductoControllerVolumeTestGuardar {

    @Autowired
    private ProductoController productoController;

    @Test
    public void testGuardarProductoVolume() {
        int numeroRegistros = 1000;
        List<Producto> productos = new ArrayList<>();

        for (int i = 0; i < numeroRegistros; i++) {
            Producto producto = new Producto();
            producto.setCodigo("HAM-" + i);
            producto.setNombreProducto("Hamburguesa EasyBurger " + i);
            producto.setDescripcion("Descripcion hamburguesa prueba volumen " + i);
            producto.setPrecio(BigDecimal.valueOf(15000.0 + i));
            producto.setCategoria("Hamburguesas");
            producto.setDisponible(true);
            productos.add(producto);
        }

        productos.forEach(producto -> productoController.guardar(producto));
    }
}