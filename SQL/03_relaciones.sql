--=======================================================================
-- Archivo: 03_relaciones.sql
-- Proyecto: EasyBurger
-- Autores: Jair Rodriguez y Sebastian Caballero
-- Fecha: 8-7-26
-- Descripcion: creacion de las claves foraneas de la base de datos
--=======================================================================

--tabla pedido

alter table pedido
add constraint fk_pedido_cliente
foreign key id_usuario_cliente
references usuario(id_usuario)

alter table pedido
add constraint fk_pedido_empleado
foreign key id_usuario_empleado
references usuario(id_usuario)

alter table pedido
add constraint fk_pedido_mesa
foreign key id_mesa
references mesa(id_mesa)

--tabla 

alter table 
add constraint
foreign key
references

alter table
add constraint
foreign key
references

alter table
add constraint
foreign key
references

alter table
add constraint
foreign key
references

alter table
add constraint
foreign key
references

alter table
add constraint
foreign key
references

alter table
add constraint
foreign key
references

alter table
add constraint
foreign key
references