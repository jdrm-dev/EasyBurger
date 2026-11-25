package com.easyburger.controllerTest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import com.easyburger.easyburger_web.EasyburgerWebApplication;
import com.easyburger.easyburger_web.modelo.Producto;
import com.easyburger.easyburger_web.repositorio.ProductoRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = EasyburgerWebApplication.class)
public class ProductoControllerVolumeTestListarId {

    @Autowired
    private ProductoRepository productoRepository;

    @Test
    public void testListarPorId() {
        int numeroRegistros = 1000;

        for (int i = 1; i <= numeroRegistros; i++) {
            Optional<Producto> producto = productoRepository.findById(i);
            assertTrue(producto.isPresent());
        }
    }
}