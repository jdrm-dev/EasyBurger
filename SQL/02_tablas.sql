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
    tipo_documento enum ('CC', 'CE', 'TI', 'PP', 'NIT') not null,
    numero_documento varchar(20) unique not null,
    nombres varchar (100) not null,
    apellidos varchar (100) not null,
    correo varchar (100) unique not null,
    celular varchar(14) not null,
    contrasena varchar (255) not null,
    rol enum('Administrador', 'Mesero', 'Domiciliario', 'Cajero', 'Cliente', 'Cocinero') not null,
    direccion varchar (200)
);

--tabla mesa

create table mesa (
    id_mesa int primary key,
    capacidad int not null,
    estado enum ('Disponible', 'Ocupada') not null
);

--tabla producto

create table producto(
    id_producto int auto_increment primary key,
    codigo varchar (20) unique not null,
    nombre_producto varchar (100) not null,
    descripcion text not null,
    precio decimal (10,2) not null,
    categoria enum ('Hamburguesas', 'Bebidas', 'Adiciones', 'Combos', 'Postres') not null,
    disponible boolean default true not null
);

--tabla cupon

create table cupon(

    id_cupon int auto_increment primary key,
    codigo varchar (20) unique not null,
    tipo_descuento enum ('Porcentaje', 'Valor_fijo') not null,
    descuento decimal (5,2) not null,
    vencimiento date not null,
    estado enum ('Vigente', 'Vencido') not null

);