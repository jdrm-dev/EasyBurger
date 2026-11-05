/*=======================================================================
--Archivo: 02_tablas.sql
--Proyecto: EasyBurger
--Autores: Jair Rodriguez y Sebastian Caballero
--Fecha: 7-7-26
--Descripcion: creacion de las tablas de la bd
--=======================================================================*/

-- tabla usuarios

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

-- tabla mesa

create table mesa (
    id_mesa int primary key,
    capacidad int not null,
    estado enum ('Disponible', 'Ocupada') not null
);

-- tabla producto

create table producto(
    id_producto int auto_increment primary key,
    codigo varchar (20) unique not null,
    nombre_producto varchar (100) not null,
    descripcion text not null,
    precio decimal (10,2) not null,
    categoria enum ('Hamburguesas', 'Bebidas', 'Adiciones', 'Combos', 'Postres') not null,
    disponible boolean default true not null
);

-- tabla cupon

create table cupon(

    id_cupon int auto_increment primary key,
    codigo varchar (20) unique not null,
    tipo_descuento enum ('Porcentaje', 'Valor fijo') not null,
    descuento decimal (5,2) not null,
    vencimiento date not null,
    estado enum ('Vigente', 'Vencido') not null
);

-- tabla pedido

create table pedido (

    id_pedido int auto_increment primary key,
    fecha datetime not null,
    tipo enum ('Fisico', 'Online', 'Para llevar') not null,
    estado enum ('En proceso', 'En camino', 'Entregado'),
    id_usuario_cliente int,
    id_usuario_empleado int,
    id_mesa int
);

-- tabla detalle_pedido

create table detalle_pedido(

    id_detalle int auto_increment primary key,
    cantidad int not null, 
    precio_unitario decimal (10,2) not null,
    adiciones varchar(200),
    id_pedido int,
    id_producto int
);

-- tabla factura

create table factura(

    id_factura int auto_increment primary key,
    fecha datetime not null,
    subtotal decimal (10,2) not null,
    descuento decimal (10,2) not null,
    total decimal (10,2) not null,
    id_pedido int,
    id_usuario_empleado int,
    id_cupon int
);

-- tabla pago

create table pago(

    id_pago int auto_increment primary key,
    metodo_pago enum ('Efectivo', 'Transferencia', 'Qr', 'Tarjeta Debito', 'Tarjeta Credito') not null,
    monto decimal (10,2) not null,
    fecha datetime not null,
    estado enum ('Pagado', 'Pendiente') not null,
    id_factura int
);

-- tabla calificacion

create table calificacion(
    
    id_calificacion int auto_increment primary key,
    estrellas enum ('1', '2', '3', '4', '5') not null,
    comentario text,
    fecha datetime not null,
    id_pedido int
);