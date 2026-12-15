DROP DATABASE IF EXISTS vetcare;
CREATE DATABASE vetcare CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE vetcare;

CREATE TABLE tipo_mascota (
    id_tipo INT PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL
);

INSERT INTO tipo_mascota (id_tipo, nombre) VALUES (1, 'Perro'), (2, 'Gato');

CREATE TABLE mascota (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_tipo INT NOT NULL,
    nombre VARCHAR(60) NOT NULL,
    edad INT NOT NULL,
    peso DECIMAL(5,2) NOT NULL,
    raza VARCHAR(60) NULL,
    vacuna_antirrabica BOOLEAN NULL,
    es_indoor BOOLEAN NULL,
    CONSTRAINT fk_mascota_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_mascota(id_tipo)
);