-- LumièreSoft - Módulo de pacientes
-- Script de creación de la base de datos y la tabla pacientes.
-- Se ejecuta en MySQL Workbench antes de correr el proyecto.

CREATE DATABASE IF NOT EXISTS lumieresoft
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish_ci;

USE lumieresoft;

CREATE TABLE IF NOT EXISTS pacientes (
    id_paciente       INT AUTO_INCREMENT PRIMARY KEY,
    numero_documento  VARCHAR(20)  NOT NULL UNIQUE,
    nombres           VARCHAR(60)  NOT NULL,
    apellidos         VARCHAR(60)  NOT NULL,
    fecha_nacimiento  DATE         NOT NULL,
    telefono          VARCHAR(15)  NOT NULL,
    correo            VARCHAR(100) NOT NULL,
    tipo_piel         VARCHAR(20)  NOT NULL,
    tiene_alergias    BOOLEAN      NOT NULL DEFAULT FALSE
);

-- Datos de prueba
INSERT INTO pacientes (numero_documento, nombres, apellidos, fecha_nacimiento, telefono, correo, tipo_piel, tiene_alergias)
VALUES
    ('1012345678', 'Laura',  'Gómez Ruiz',     '1998-04-12', '3104567890', 'laura.gomez@correo.com',  'Mixta', FALSE),
    ('1023456789', 'Camilo', 'Pérez Torres',   '1995-09-30', '3207654321', 'camilo.perez@correo.com', 'Grasa', TRUE),
    ('1034567890', 'Valeria','Rincón Moreno',  '2001-01-05', '3001112233', 'valeria.rincon@correo.com','Seca',  FALSE);
