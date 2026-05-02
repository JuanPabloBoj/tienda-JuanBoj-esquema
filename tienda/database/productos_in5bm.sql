drop database if exists tiendadb_in5bm;

create database tiendadb_in5bm;

use tiendadb_in5bm;

create table usuarios(
codigo_usuario int primary key auto_increment,
ussername varchar(45),
password varchar(100),
email varchar(60),
rol varchar(45),
estado boolean
);

create table clientes(
dpi_cliente bigint primary key,
nombre_cliente varchar(50),
apellido_cliente varchar(50),
direccion varchar(100),
estado boolean
);

create table productos(
codigo_producto int primary key auto_increment,
nombre_producto varchar(60),
precio decimal(10,2),
stock int,
estado boolean
);

create table ventas(
codigo_venta int primary key auto_increment,
fecha_venta date,
total decimal(10,2),
estado boolean,
clientes_dpi_cliente bigint,
usuarios_codigo_usuario int,
foreign key (clientes_dpi_cliente) references clientes(dpi_cliente) on delete cascade,
foreign key (usuarios_codigo_usuario) references usuarios(codigo_usuario) on delete cascade
);

create table detalleventa(
codigo_detalle_venta int primary key auto_increment,
cantidad int,
precio_unitario decimal(10,2),
subtotal decimal(10,2),
productos_codigo_producto int,
ventas_codigo_venta int,
foreign key (productos_codigo_producto) references productos(codigo_producto) on delete cascade,
foreign key (ventas_codigo_venta) references ventas(codigo_venta) on delete cascade
);

INSERT INTO usuarios (ussername, password, email, rol, estado)
VALUES ('Angel','$2a$10$og2lBsvpUWlK977jF/vC2uG1G4scMRgYW./ravcsM7EzblA5CcPqq', 'angel@mail.com','ADMIN',true);

INSERT INTO clientes (dpi_cliente, nombre_cliente, apellido_cliente, direccion, estado)
VALUES (1234567890101, 'Juan', 'Perez', 'Zona 1, Guatemala', true);

INSERT INTO productos (nombre_producto, precio, stock, estado)
VALUES ('Laptop', 4500.00, 10, true);

INSERT INTO ventas (fecha_venta, total, estado, clientes_dpi_cliente, usuarios_codigo_usuario)
VALUES (NOW(), 4500.00, true, 1234567890101, 1);

INSERT INTO detalleventa (cantidad, precio_unitario, subtotal, productos_codigo_producto, ventas_codigo_venta)
VALUES (1, 4500.00, 4500.00, 1, 1);