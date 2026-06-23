create database sena_crud;
USE sena_crud;

create table clientes (
id int auto_increment primary key,
nombre varchar(100) NOT NULL,
correo varchar(100) NOT NULL,
telefono varchar(20) NOT NULL
);
