--=======================================================================
--Archivo: 02_tablas.sql
--Proyecto: EasyBurger
--Autores: Jair Rodriguez y Sebastian Caballero
--Fecha: 7-7-26
--Descripcion: creacion de las tablas de la bd
--=======================================================================

--tabla usuarios

create table usuario(
id_usuario int auto_increment primary key,
cc bigint unique not null,
nombre varchar (100) not null,
correo varchar (100) unique,
celular varchar(14) not null,
contrasena varchar (255) not null,
rol enum("Administrador", "Cliente", "Empleado") not null,
direccion varchar (200) not null,
);