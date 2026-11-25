package com.easyburger.controllerTest;

import com.easyburger.easyburger_web.EasyburgerWebApplication;
import com.easyburger.easyburger_web.controlador.ProductoController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = EasyburgerWebApplication.class)
public class ProductoControllerTestEliminar {

    @Autowired
    private ProductoController productoController;

    @Test
    public void testVolumenBorrar() {
        int numeroRegistros = 1000;

        for (int i = 1; i <= numeroRegistros; i++) {
            productoController.eliminar(i);
        }
    }
}