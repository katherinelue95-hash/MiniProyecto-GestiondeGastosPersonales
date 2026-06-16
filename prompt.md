# Prompt Optimizado para Agente de Desarrollo IA

## Objetivo

Actúa como un desarrollador Senior especializado en Java, Swing, JDBC y SQL Server.

Debes generar un proyecto completo de escritorio llamado **Sistema de Gestión de Finanzas Personales**, siguiendo estrictamente los requerimientos descritos a continuación.

---

# Tecnologías Obligatorias

* Java 21
* Swing
* JDBC
* SQL Server
* Programación Orientada a Objetos
* Arquitectura por capas
* Patrón DAO
* Git/GitHub

---

# Arquitectura del Proyecto

Organiza el código utilizando la siguiente estructura:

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

# Base de Datos

Crear la base de datos:

```sql
CREATE DATABASE GestionFinanzasDB;
GO
```

### Tabla Usuarios

```sql
CREATE TABLE Usuarios (
    idUsuario INT IDENTITY(1,1) PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    clave VARCHAR(255) NOT NULL
);
```

### Tabla Categorias

```sql
CREATE TABLE Categorias (
    idCategoria INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);
```

### Tabla Movimientos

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

# Requerimientos Funcionales

## Login

Implementar autenticación mediante:

* Usuario
* Contraseña

Características:

* Validar credenciales desde SQL Server.
* Mostrar mensaje de error cuando las credenciales sean incorrectas.
* Abrir el formulario principal cuando el acceso sea válido.
* Permitir cerrar sesión.

---

## Gestión de Categorías

Implementar CRUD completo para categorías.

Funciones:

* Agregar categoría.
* Modificar categoría.
* Eliminar categoría.
* Consultar categorías.

Mostrar la información mediante JTable.

---

## Gestión de Movimientos Financieros

Implementar CRUD completo para movimientos.

Campos:

* Tipo de movimiento (Ingreso o Gasto).
* Descripción.
* Categoría.
* Monto.
* Fecha.

Mostrar la información mediante JTable.

---

## Búsquedas

Permitir búsquedas por:

* Descripción.
* Categoría.
* Fecha.
* Rango de fechas.
* Monto.

---

## Reportes

Implementar:

### Total Gastado

Mostrar la suma total de todos los gastos.

### Total por Categoría

Mostrar el total acumulado por categoría.

### Gastos del Mes Actual

Mostrar únicamente los movimientos correspondientes al mes actual.

---

# Reglas de Negocio

Validar obligatoriamente:

* No permitir montos negativos.
* No permitir montos iguales a cero.
* No permitir fechas futuras.
* La descripción es obligatoria.
* La categoría es obligatoria.
* No permitir eliminar categorías asociadas a movimientos.
* Todo movimiento debe pertenecer a un usuario registrado.

Mostrar mensajes claros utilizando JOptionPane.

---

# Requisitos de la Interfaz Swing

## FrmLogin

Controles:

* JTextField usuario.
* JPasswordField contraseña.
* JButton Iniciar Sesión.
* JButton Salir.

---

## FrmPrincipal

Debe contener:

* Menú principal.
* Acceso a Categorías.
* Acceso a Movimientos.
* Acceso a Reportes.
* Opción Cerrar Sesión.

---

## FrmCategorias

Controles:

* JTextField nombre.
* JTable categorías.
* Botón Guardar.
* Botón Modificar.
* Botón Eliminar.
* Botón Limpiar.

---

## FrmMovimientos

Controles:

* JComboBox tipoMovimiento.
* JTextField descripción.
* JComboBox categoría.
* JTextField monto.
* JDateChooser o campo fecha.
* JTable movimientos.

Botones:

* Guardar.
* Modificar.
* Eliminar.
* Buscar.
* Limpiar.

---

# Requisitos de Programación

Aplicar:

* Encapsulamiento.
* Constructores.
* Getters y Setters.
* Manejo de excepciones.
* PreparedStatement.
* ResultSet.
* Try-with-resources cuando sea posible.
* Comentarios descriptivos.

---

# Requisitos del Código

Generar:

* Código completamente funcional.
* Código compilable en IntelliJ IDEA.
* Clases separadas por responsabilidad.
* Métodos reutilizables.
* Comentarios explicativos en español.

---

# Resultado Esperado

Generar todas las clases Java necesarias, scripts SQL, formularios Swing, DAOs, lógica de negocio y código JDBC para obtener una aplicación funcional de gestión de finanzas personales con autenticación, persistencia en SQL Server y arquitectura por capas.
