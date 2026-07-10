CREATE DATABASE IF NOT EXISTS dominic_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE dominic_db;

CREATE TABLE IF NOT EXISTS rol (
  id_rol INT PRIMARY KEY AUTO_INCREMENT,
  nombre_rol VARCHAR(50) NOT NULL,
  descripcion VARCHAR(150)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO rol VALUES
  (1,'cliente','Usuario que alquila vehículos'),
  (2,'propietario','Dueño de vehículos'),
  (3,'administrador','Administrador del sistema')
ON DUPLICATE KEY UPDATE nombre_rol = nombre_rol;

CREATE TABLE IF NOT EXISTS categoria_vehiculo (
  id_categoria INT PRIMARY KEY AUTO_INCREMENT,
  nombre_categoria VARCHAR(50) NOT NULL,
  descripcion VARCHAR(150)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO categoria_vehiculo VALUES
  (1,'Sedán','Vehículos cómodos para uso urbano'),
  (2,'SUV','Vehículos familiares y espaciosos'),
  (3,'Pickup','Vehículos resistentes para distintos terrenos')
ON DUPLICATE KEY UPDATE nombre_categoria = nombre_categoria;

CREATE TABLE IF NOT EXISTS usuario (
  id_usuario INT PRIMARY KEY AUTO_INCREMENT,
  nombres VARCHAR(80) NOT NULL,
  apellidos VARCHAR(80) NOT NULL,
  correo VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  telefono VARCHAR(20),
  direccion VARCHAR(150),
  id_rol INT DEFAULT 1,
  estado VARCHAR(20) DEFAULT 'activo',
  FOREIGN KEY (id_rol) REFERENCES rol(id_rol)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO usuario (
  id_usuario,
  nombres,
  apellidos,
  correo,
  password,
  telefono,
  direccion,
  id_rol,
  estado
)
VALUES (
  100,
  'Propietario',
  'Dominic',
  'propietario@dominic.com',
  SHA2('Propietario123', 256),
  '999999999',
  'Lima',
  2,
  'activo'
)
ON DUPLICATE KEY UPDATE correo = correo;

CREATE TABLE IF NOT EXISTS vehiculo (
  id_vehiculo INT PRIMARY KEY AUTO_INCREMENT,
  id_categoria INT NOT NULL,
  id_propietario INT NOT NULL,
  nombre VARCHAR(100) NOT NULL,
  marca VARCHAR(50) NOT NULL,
  modelo VARCHAR(50) NOT NULL,
  anio YEAR NOT NULL,
  precio_dia DECIMAL(10,2) NOT NULL,
  descripcion VARCHAR(200),
  placa VARCHAR(20) NOT NULL UNIQUE,
  imagen VARCHAR(150),
  estado VARCHAR(30) NOT NULL DEFAULT 'Disponible',
  fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion DATETIME NULL DEFAULT NULL
    ON UPDATE CURRENT_TIMESTAMP,

  CONSTRAINT fk_vehiculo_categoria
    FOREIGN KEY (id_categoria)
    REFERENCES categoria_vehiculo(id_categoria),

  CONSTRAINT fk_vehiculo_propietario
    FOREIGN KEY (id_propietario)
    REFERENCES usuario(id_usuario),

  CONSTRAINT chk_vehiculo_precio
    CHECK (precio_dia > 0),

  CONSTRAINT chk_vehiculo_anio
    CHECK (anio BETWEEN 1980 AND 2030)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO vehiculo (
  id_vehiculo,
  id_categoria,
  id_propietario,
  nombre,
  marca,
  modelo,
  anio,
  precio_dia,
  descripcion,
  placa,
  imagen,
  estado
)
VALUES
  (
    1,
    1,
    100,
    'Sedán Ejecutivo',
    'Toyota',
    'Corolla',
    2022,
    150.00,
    'Vehículo cómodo y eficiente para uso urbano.',
    'ABC-123',
    'img/auto1.jpg',
    'Disponible'
  ),
  (
    2,
    2,
    100,
    'SUV Familiar',
    'Hyundai',
    'Santa Fe',
    2023,
    230.00,
    'Vehículo amplio y seguro para viajes familiares.',
    'DEF-456',
    'img/auto2.jpg',
    'Disponible'
  ),
  (
    3,
    3,
    100,
    'Pickup 4x4',
    'Toyota',
    'Hilux',
    2021,
    280.00,
    'Vehículo resistente para distintos terrenos.',
    'GHI-789',
    'img/auto3.jpg',
    'Disponible'
  )
ON DUPLICATE KEY UPDATE nombre = VALUES(nombre);


CREATE TABLE IF NOT EXISTS reserva (
  id_reserva INT PRIMARY KEY AUTO_INCREMENT,
  id_usuario INT NOT NULL,
  id_vehiculo INT NOT NULL,
  fecha_inicio DATE NOT NULL,
  fecha_fin DATE NOT NULL,
  mensaje VARCHAR(250),
  estado_reserva VARCHAR(30) NOT NULL DEFAULT 'Pendiente',
  fecha_registro DATETIME DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario),
  FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id_vehiculo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS historial_reservas (
  id_historial INT PRIMARY KEY AUTO_INCREMENT,
  id_reserva INT NOT NULL,
  estado_anterior VARCHAR(30) NOT NULL,
  estado_nuevo VARCHAR(30) NOT NULL,
  fecha_cambio DATETIME DEFAULT CURRENT_TIMESTAMP,
  observacion VARCHAR(150),
  FOREIGN KEY (id_reserva) REFERENCES reserva(id_reserva)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS pago (
  id_pago INT PRIMARY KEY AUTO_INCREMENT,
  id_reserva INT NOT NULL,
  proveedor_pago VARCHAR(50) DEFAULT 'Culqi',
  monto DECIMAL(10,2) NOT NULL,
  estado_pago VARCHAR(30) DEFAULT 'pendiente',
  fecha_pago DATETIME DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (id_reserva) REFERENCES reserva(id_reserva)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
