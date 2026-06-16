# Requerimientos del Mini Proyecto

# Sistema de Gestión de Finanzas Personales

## Descripción General

El Sistema de Gestión de Finanzas Personales permitirá a los usuarios administrar sus ingresos y gastos mediante una aplicación de escritorio desarrollada en Java Swing. La información será almacenada de forma permanente en una base de datos SQL Server utilizando JDBC para la conexión y manipulación de datos.

---

# Objetivo General

Desarrollar una aplicación de escritorio utilizando Java Swing que permita gestionar ingresos y gastos personales mediante operaciones CRUD, autenticación de usuarios y generación de reportes básicos, almacenando la información en SQL Server.

---

# Requerimientos Funcionales

## RF01 - Autenticación de Usuarios

El sistema deberá permitir el acceso mediante usuario y contraseña.

### Funcionalidades

* Iniciar sesión.
* Validar credenciales.
* Restringir acceso a usuarios no registrados.
* Cerrar sesión.

---

## RF02 - Gestión de Categorías

El sistema deberá permitir administrar categorías personalizadas para clasificar los movimientos financieros.

### Operaciones

* Crear categoría.
* Modificar categoría.
* Eliminar categoría.
* Consultar categorías.

### Ejemplos

* Alimentación
* Transporte
* Salud
* Educación
* Entretenimiento
* Servicios

---

## RF03 - Registro de Movimientos Financieros

El sistema deberá permitir registrar movimientos financieros.

### Datos requeridos

* Tipo de movimiento (Ingreso o Gasto).
* Descripción.
* Categoría.
* Monto.
* Fecha.

---

## RF04 - Consulta de Movimientos

El sistema deberá mostrar todos los movimientos registrados mediante una tabla.

### Información mostrada

* ID
* Tipo
* Descripción
* Categoría
* Monto
* Fecha

---

## RF05 - Modificación de Movimientos

El usuario podrá seleccionar un movimiento existente y modificar cualquiera de sus datos.

---

## RF06 - Eliminación de Movimientos

El usuario podrá eliminar movimientos registrados previamente.

### Condición

El sistema deberá solicitar confirmación antes de eliminar el registro.

---

## RF07 - Búsqueda de Información

El sistema deberá permitir realizar búsquedas mediante los siguientes filtros:

* Descripción.
* Categoría.
* Fecha específica.
* Rango de fechas.
* Monto.

---

## RF08 - Reporte de Total Gastado

El sistema deberá calcular y mostrar el total acumulado de gastos registrados.

---

## RF09 - Reporte por Categoría

El sistema deberá mostrar el total de gastos agrupados por categoría.

---

## RF10 - Reporte Mensual

El sistema deberá mostrar los movimientos financieros correspondientes al mes actual.

---

# Requerimientos No Funcionales

## RNF01

La aplicación deberá desarrollarse utilizando Java Swing.

## RNF02

La persistencia de datos deberá realizarse mediante SQL Server.

## RNF03

La comunicación con la base de datos deberá implementarse mediante JDBC.

## RNF04

La aplicación deberá desarrollarse aplicando Programación Orientada a Objetos.

## RNF05

El código deberá estar documentado mediante comentarios descriptivos.

## RNF06

La aplicación deberá utilizar arquitectura por capas.

### Capas

* Entidades
* Persistencia
* Lógica de Negocio
* Presentación

## RNF07

La interfaz gráfica deberá ser intuitiva y fácil de utilizar.

## RNF08

La aplicación deberá compilar y ejecutarse sin errores.

---

# Reglas de Negocio

## RN01

No se permitirán montos negativos.

## RN02

No se permitirán montos iguales a cero.

## RN03

La descripción será obligatoria.

## RN04

La categoría será obligatoria.

## RN05

No se permitirán fechas futuras.

## RN06

No se permitirá eliminar una categoría que posea movimientos asociados.

## RN07

Todo movimiento deberá estar asociado a un usuario registrado.

---

# Base de Datos

## Base de Datos

```sql
GestionFinanzasDB
```

## Tabla Usuarios

```sql
CREATE TABLE Usuarios (
    idUsuario INT IDENTITY(1,1) PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    clave VARCHAR(255) NOT NULL
);
```

## Tabla Categorias

```sql
CREATE TABLE Categorias (
    idCategoria INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);
```

## Tabla Movimientos

```sql
CREATE TABLE Movimientos (
    idMovimiento INT IDENTITY(1,1) PRIMARY KEY,
    tipoMovimiento VARCHAR(10) NOT NULL,
    descripcion VARCHAR(100) NOT NULL,
    monto DECIMAL(10,2) NOT NULL,
    fecha DATE NOT NULL,
    idCategoria INT NOT NULL,
    idUsuario INT NOT NULL,

    FOREIGN KEY (idCategoria)
        REFERENCES Categorias(idCategoria),

    FOREIGN KEY (idUsuario)
        REFERENCES Usuarios(idUsuario)
);
```

---

# Arquitectura del Proyecto

```text
src/
│
├── entidades
│   ├── Usuario.java
│   ├── Categoria.java
│   └── Movimiento.java
│
├── persistencia
│   ├── Conexion.java
│   ├── UsuarioDAO.java
│   ├── CategoriaDAO.java
│   └── MovimientoDAO.java
│
├── negocio
│   ├── UsuarioBL.java
│   ├── CategoriaBL.java
│   └── MovimientoBL.java
│
├── presentacion
│   ├── FrmLogin.java
│   ├── FrmPrincipal.java
│   ├── FrmCategorias.java
│   └── FrmMovimientos.java
│
└── Main.java
```

---

# Tecnologías Utilizadas

* Java 21
* Java Swing
* JDBC
* SQL Server
* GitHub
* IntelliJ IDEA

---

# Distribución del Equipo

## Integrante 1

* Diseño de base de datos.
* Clases de conexión JDBC.
* DAO.
* Lógica de negocio.

## Integrante 2

* Interfaces gráficas Swing.
* Eventos.
* Validaciones.
* Integración general y pruebas.
