# TCSWPractica01: Introducción a SIGLENTON y Patrones en Java (PostgreSQL)

Este proyecto es una práctica de Ingeniería de Software (TCSW) centrada en la aplicación de **Principios de Programación Orientada a Objetos (POO)** y la implementación de **Patrones de Diseño** en Java. El objetivo principal es establecer una base sólida en el manejo de la **persistencia de datos** utilizando JDBC y PostgreSQL.

## 🎯 Conceptos Clave Implementados

El proyecto está diseñado para demostrar la comprensión de los siguientes conceptos:

### 1. Patrones de Diseño

| Patrón | Clases | Propósito |
| :--- | :--- | :--- |
| **Singleton** | `ConexionDB`, `SingletonSample`, `SingletonSampleDos` | Asegura que solo exista **una única instancia** de la clase de conexión para una gestión eficiente de recursos y demuestra diferentes enfoques de inicialización (Lazy vs. Thread-Safe).  |
| **Strategy (Simple)** | `Mensaje`, `IMensaje`, `Saludo`, `Despedida` | Define un conjunto de comportamientos (mensajes de saludo/despedida) que son intercambiables en tiempo de ejecución a través de interfaces, demostrando el **polimorfismo**. |

### 2. Persistencia y Conexión

* **`ConexionDB.java`**: La clase central que gestiona la conexión a **PostgreSQL** mediante JDBC. Está implementada como un Singleton para controlar el acceso a la base de datos.
* **`TCSWPractica01.java`**: Clase principal que ejemplifica el uso del Singleton de conexión (`ConexionDB.getInstance()`) para ejecutar un **`INSERT`** directo en la tabla `empleados`.

### 3. Buenas Prácticas y POO

* **Encapsulamiento y Sobrecarga:** La clase `Ejemplo` demuestra el uso de atributos privados, métodos *getters/setters*, y la sobrecarga de constructores.
* **Logging:** Se utiliza `java.util.logging.Logger` en todas las clases para un seguimiento de eventos estructurado, en lugar de la impresión directa por consola.

---

## ⚙️ Configuración y Requisitos

Para compilar y ejecutar este proyecto correctamente, debes cumplir con los siguientes requisitos del entorno de base de datos:

1.  **Driver JDBC:** El driver de PostgreSQL debe estar incluido en las librerías del proyecto.
2.  **Base de Datos Activa:**
    * **Motor:** PostgreSQL.
    * **Nombre de BD:** `ejemplo`
    * **Host:** `localhost:5432`
3.  **Credenciales de Conexión (configuradas en `ConexionDB.java`):**
    * **Usuario (usr):** `postgres`
    * **Contraseña (pwd):** `pastel`
4.  **Esquema:** Debe existir una tabla llamada `empleados` con las columnas necesarias para aceptar el `INSERT` de prueba (ej. `clave`, `nombre`, `direccion`, `telefono`).

---

