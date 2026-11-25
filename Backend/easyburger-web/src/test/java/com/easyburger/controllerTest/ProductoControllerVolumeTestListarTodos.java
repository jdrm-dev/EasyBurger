package com.easyburger.controllerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.easyburger.easyburger_web.EasyburgerWebApplication;
import com.easyburger.easyburger_web.modelo.Producto;
import com.easyburger.easyburger_web.repositorio.ProductoRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = EasyburgerWebApplication.class)
public class ProductoControllerVolumeTestListarTodos {

    @Autowired
    private ProductoRepository productoRepository;

    @Test
    public void testListarTodosVolume() {
        int numeroRegistrosEsperados = 1000;
        List<Producto> productos = productoRepository.findAll();
        assertEquals(numeroRegistrosEsperados, productos.size());
    }
}