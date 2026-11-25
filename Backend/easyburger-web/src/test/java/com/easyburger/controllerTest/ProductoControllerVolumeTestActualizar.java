package com.easyburger.controllerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.easyburger.easyburger_web.EasyburgerWebApplication;
import com.easyburger.easyburger_web.controlador.ProductoController;
import com.easyburger.easyburger_web.modelo.Producto;
import com.easyburger.easyburger_web.repositorio.ProductoRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = EasyburgerWebApplication.class)
public class ProductoControllerVolumeTestActualizar {

    @Autowired
    private ProductoController productoController;

    @Autowired
    private ProductoRepository productoRepository;

    @Test
    public void testActualizarVolume() {
        int numeroRegistros = 1000;
        List<Producto> productos = new ArrayList<>();

        for (int i = 0; i < numeroRegistros; i++) {
            Producto producto = new Producto();
            producto.setCodigo("HAM-" + i);
            producto.setNombreProducto("Hamburguesa EasyBurger " + i);
            producto.setDescripcion("Descripcion hamburguesa " + i);
            producto.setPrecio(BigDecimal.valueOf(15000.0 + i));
            producto.setCategoria("Hamburguesas");
            producto.setDisponible(true);
            productos.add(producto);
        }

        // Modificamos los datos
        for (int i = 1; i <= numeroRegistros; i++) {
            Optional<Producto> prodActualizar = productoRepository.findById(i);
            if (prodActualizar.isPresent()) {
                Producto producto = prodActualizar.get();
                producto.setNombreProducto("ProductoActualizado" + i);
                productoController.guardar(producto);
            }
        }

        // Verificamos que el cambio se hizo consultando por ID
        for (int i = 1; i <= numeroRegistros; i++) {
            Optional<Producto> productoAct = productoRepository.findById(i);
            if (productoAct.isPresent()) {
                Producto producto = productoAct.get();
                assertEquals("ProductoActualizado" + i, producto.getNombreProducto());
            }
        }
    }
}
