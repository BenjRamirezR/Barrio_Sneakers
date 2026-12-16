create database barrio_sneakers;
USE barrio_sneakers;

CREATE TABLE usuario (
    id INT UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    usuario VARCHAR(100) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL
);

create table zapatilla (
    sku varchar(8) primary key,
    tipo varchar(10) not null,
    marca varchar(20) not null,
    modelo varchar(50) not null,
    talla int not null,
    precio_base int not null,
    estado varchar(20),
    pisada varchar(15),
    amortiguacion varchar(10),
    terreno varchar(10),
    material varchar(15),
    cana varchar(10)
);

alter table zapatilla add column cantidad int not null default 0;

insert into usuario (usuario, contrasena) values ("admin", "Informatica.26");

select * from zapatilla;