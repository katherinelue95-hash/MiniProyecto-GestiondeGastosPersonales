-- =============================================
-- Script de creación de la base de datos
-- Sistema de Gestión de Finanzas Personales
-- =============================================

-- Crear la base de datos
CREATE DATABASE GestionFinanzasDB;
GO

USE GestionFinanzasDB;
GO

-- =============================================
-- Tabla: Usuarios
-- Almacena las credenciales de los usuarios
-- =============================================
CREATE TABLE Usuarios (
    idUsuario INT IDENTITY(1,1) PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    clave VARCHAR(255) NOT NULL
);
GO

-- =============================================
-- Tabla: Categorias
-- Almacena las categorías de los movimientos
-- =============================================
CREATE TABLE Categorias (
    idCategoria INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);
GO

-- =============================================
-- Tabla: Movimientos
-- Almacena los ingresos y gastos del usuario
-- =============================================
CREATE TABLE Movimientos (
    idMovimiento INT IDENTITY(1,1) PRIMARY KEY,
    tipoMovimiento VARCHAR(10) NOT NULL,       -- 'Ingreso' o 'Gasto'
    descripcion VARCHAR(100) NOT NULL,
    monto DECIMAL(10,2) NOT NULL,
    fecha DATE NOT NULL,
    idCategoria INT NOT NULL,
    idUsuario INT NOT NULL,

    CONSTRAINT FK_Movimientos_Categorias
        FOREIGN KEY (idCategoria)
        REFERENCES Categorias(idCategoria),

    CONSTRAINT FK_Movimientos_Usuarios
        FOREIGN KEY (idUsuario)
        REFERENCES Usuarios(idUsuario)
);
GO

-- =============================================
-- Datos iniciales
-- =============================================

-- Usuario por defecto (admin / admin123)
INSERT INTO Usuarios (usuario, clave) VALUES ('admin', 'admin123');
GO

-- Categorías iniciales
INSERT INTO Categorias (nombre) VALUES ('Alimentación');
INSERT INTO Categorias (nombre) VALUES ('Transporte');
INSERT INTO Categorias (nombre) VALUES ('Servicios');
INSERT INTO Categorias (nombre) VALUES ('Entretenimiento');
INSERT INTO Categorias (nombre) VALUES ('Salud');
INSERT INTO Categorias (nombre) VALUES ('Educación');
INSERT INTO Categorias (nombre) VALUES ('Vivienda');
INSERT INTO Categorias (nombre) VALUES ('Otros');
GO
