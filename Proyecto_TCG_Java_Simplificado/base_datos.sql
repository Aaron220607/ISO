-- MySQL 8. Ejecutar una vez en una base nueva. No elimina datos existentes.
CREATE DATABASE IF NOT EXISTS tcg_casos_uso CHARACTER SET utf8mb4;
USE tcg_casos_uso;
CREATE TABLE usuario (
 id_usuario INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL,
 email VARCHAR(150) NOT NULL UNIQUE, contrasena VARCHAR(150) NOT NULL,
 rol ENUM('COMPRADOR','VENDEDOR') NOT NULL,
 estado ENUM('ACTIVO','SUSPENDIDO','EXPULSADO') NOT NULL DEFAULT 'ACTIVO'
) ENGINE=InnoDB;
CREATE TABLE revisor (
 id_revisor INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL,
 email VARCHAR(150) NOT NULL UNIQUE, contrasena VARCHAR(150) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE publicacion (
 id_publicacion INT AUTO_INCREMENT PRIMARY KEY, id_vendedor INT NOT NULL,
 nombre VARCHAR(100) NOT NULL, juego ENUM('MAGIC','YUGIOH','POKEMON','ONEPIECE') NOT NULL,
 precio DECIMAL(10,2) NOT NULL CHECK (precio>=0), fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
 estado ENUM('PENDIENTE','PUBLICADA','VENDIDA','RETIRADA') NOT NULL DEFAULT 'PUBLICADA',
 FOREIGN KEY(id_vendedor) REFERENCES usuario(id_usuario)
) ENGINE=InnoDB;
CREATE TABLE valoracion (
 id_valoracion INT AUTO_INCREMENT PRIMARY KEY, id_publicacion INT NOT NULL UNIQUE,
 nota INT NOT NULL CHECK (nota BETWEEN 1 AND 10), fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(id_publicacion) REFERENCES publicacion(id_publicacion)
) ENGINE=InnoDB;
CREATE TABLE compra (
 id_compra INT AUTO_INCREMENT PRIMARY KEY, id_comprador INT NOT NULL,
 id_publicacion INT NOT NULL UNIQUE, fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
 estado ENUM('REGISTRADA') NOT NULL DEFAULT 'REGISTRADA',
 FOREIGN KEY(id_comprador) REFERENCES usuario(id_usuario), FOREIGN KEY(id_publicacion) REFERENCES publicacion(id_publicacion)
) ENGINE=InnoDB;
CREATE TABLE incidencia (
 id_incidencia INT AUTO_INCREMENT PRIMARY KEY, id_autor INT NOT NULL,
 id_publicacion INT NULL, id_valoracion INT NULL, fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
 motivo VARCHAR(300) NOT NULL, tipo ENUM('REPORTE','QUEJA_VALORACION') NOT NULL,
 estado ENUM('PENDIENTE','RESUELTA') NOT NULL DEFAULT 'PENDIENTE',
 FOREIGN KEY(id_autor) REFERENCES usuario(id_usuario), FOREIGN KEY(id_publicacion) REFERENCES publicacion(id_publicacion),
 FOREIGN KEY(id_valoracion) REFERENCES valoracion(id_valoracion),
 CHECK ((tipo='REPORTE' AND id_publicacion IS NOT NULL AND id_valoracion IS NULL) OR
 (tipo='QUEJA_VALORACION' AND id_valoracion IS NOT NULL AND id_publicacion IS NULL))
) ENGINE=InnoDB;
CREATE TABLE informe (
 id_informe INT AUTO_INCREMENT PRIMARY KEY, id_incidencia INT NOT NULL UNIQUE,
 id_revisor INT NOT NULL, causa TEXT NOT NULL, fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(id_incidencia) REFERENCES incidencia(id_incidencia), FOREIGN KEY(id_revisor) REFERENCES revisor(id_revisor)
) ENGINE=InnoDB;
CREATE TABLE sancion (
 id_sancion INT AUTO_INCREMENT PRIMARY KEY, id_informe INT NOT NULL, id_usuario INT NOT NULL,
 tipo ENUM('AVISO','SUSPENSION','EXPULSION') NOT NULL, fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(id_informe) REFERENCES informe(id_informe), FOREIGN KEY(id_usuario) REFERENCES usuario(id_usuario)
) ENGINE=InnoDB;
-- Datos ficticios para probar. Contraseña de las tres cuentas: demo123.
-- Datos ficticios para probar.
-- Contraseña de las tres cuentas: demo123.

INSERT INTO usuario(id_usuario, nombre, email, contrasena, rol)
VALUES
(1, 'Comprador Demo', 'comprador@tcg.es', 'demo123', 'COMPRADOR'),
(2, 'Vendedor Demo', 'vendedor@tcg.es', 'demo123', 'VENDEDOR');

INSERT INTO revisor(id_revisor, nombre, email, contrasena)
VALUES
(1, 'Revisor Demo', 'revisor@tcg.es', 'demo123');

INSERT INTO publicacion(id_publicacion, id_vendedor, nombre, juego, precio)
VALUES
(1, 2, 'Pikachu', 'POKEMON', 12.50),
(2, 2, 'Dragón Blanco de Ojos Azules', 'YUGIOH', 25.00),
(3, 2, 'Sol Ring', 'MAGIC', 5.00);

INSERT INTO valoracion(id_valoracion, id_publicacion, nota)
VALUES
(1, 2, 6);

INSERT INTO incidencia(id_autor, id_publicacion, id_valoracion, motivo, tipo)
VALUES
(1, 1, NULL, 'Posible carta falsa', 'REPORTE'),
(2, NULL, 1, 'No estoy de acuerdo con la nota', 'QUEJA_VALORACION');
