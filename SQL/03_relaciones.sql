/*=======================================================================
-- Archivo: 03_relaciones.sql
-- Proyecto: EasyBurger
-- Autores: Jair Rodriguez y Sebastian Caballero
-- Fecha: 8-7-26
-- Descripcion: creacion de las claves foraneas de la base de datos
--=======================================================================*/

-- tabla pedido

alter table pedido
add constraint fk_pedido_cliente
foreign key (id_usuario_cliente)
references usuario(id_usuario);

alter table pedido
add constraint fk_pedido_empleado
foreign key (id_usuario_empleado)
references usuario(id_usuario);

alter table pedido
add constraint fk_pedido_mesa
foreign key (id_mesa)
references mesa(id_mesa);


-- tabla detalle_pedido

alter table detalle_pedido
add constraint fk_detalle_pedido
foreign key (id_pedido)
references pedido(id_pedido);

alter table detalle_pedido
add constraint fk_detalle_producto
foreign key (id_producto)
references producto(id_producto);


-- tabla factura

alter table factura
add constraint fk_factura_pedido
foreign key (id_pedido)
references pedido(id_pedido);

alter table factura
add constraint fk_factura_empleado
foreign key (id_usuario_empleado)
references usuario(id_usuario);

alter table factura
add constraint fk_factura_cupon
foreign key (id_cupon)
references cupon(id_cupon);


-- tabla pago

alter table pago
add constraint fk_pago_factura
foreign key (id_factura)
references factura(id_factura);


-- tabla calificacion

alter table calificacion
add constraint fk_calificacion_pedido
foreign key (id_pedido)
references pedido(id_pedido);