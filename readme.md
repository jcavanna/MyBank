# 🏦 Sistema Bancario ICBC ARGENTINA

**Autores:** Elías Corti — Joaquín Cavanna  
**Versión:** 1.0  
**Fecha:** 26/10/2025  
**Lenguaje:** Java (BlueJ compatible)

---

## 📘 Descripción General

El **Sistema Bancario ICBC ARGENTINA** es un proyecto de simulación bancaria desarrollado en **Java**.  
Su objetivo es representar el funcionamiento básico de una entidad bancaria digital, permitiendo la **gestión de usuarios**, **transferencias seguras**, **autenticación por sesión** y **control de operaciones**.

El sistema está diseñado para funcionar en consola, con un enfoque educativo en **estructuras de datos, POO y validaciones**.  
Integra efectos visuales, control de errores, y hasta un **minijuego interactivo del ahorcado** en caso de fallos críticos.

---

## ⚙Funcionalidades Principales

### 👤 Gestión de Usuarios

- Registro completo con validación de edad, mail, DNI y contraseña.
- Generación automática de un **ID único** (alias bancario).
- Autenticación segura con verificación de credenciales.
- Eliminación de cuentas con confirmación manual.

### 💸 Operaciones Bancarias

- **Ingreso de dinero:** permite sumar fondos al saldo del usuario.
- **Retiro de dinero:** valida saldo suficiente antes de descontar.
- **Transferencias:** envío de dinero entre usuarios con control de ID, saldo y confirmación final.
- **Historial de transferencias:** muestra los movimientos realizados con fecha, monto y destinatario.

### 🧩 Extras

- **Sistema de menús dinámicos** con validaciones numéricas.
- **Efecto de escritura tipo máquina de escribir** mediante `Thread.sleep()`.
- **Juego del ahorcado** como evento de seguridad (si falla el retiro).
- **ASCII art animado de invasión hacker** para reforzar la experiencia visual.

---

## 🧱 Estructura del Proyecto

📁 src/
│
├── 📄 Banco.java → Clase principal del sistema. Maneja sesiones, menús y lógica general.
├── 📄 Usuarios.java → Clase modelo con datos personales, validaciones y control de transferencias.
├── 📄 Transferencia.java → Clase que modela las transacciones entre usuarios.
├── 📄 Prueba.java → Clase de prueba que inicializa el sistema con usuarios de ejemplo.
├── 📄 txt.java → Juego del Ahorcado (evento especial del sistema).
└── 📄 txt2.java → ASCII Art animado estilo “invasión hacker”.

---

## 🧠 Conceptos Aplicados

- **Programación Orientada a Objetos (POO)**
  - Clases, objetos, encapsulamiento y reutilización.
- **Estructuras de datos dinámicas**
  - `ArrayList` para manejar usuarios y transferencias.
- **Control de flujo y manejo de errores**
  - Uso de `try-catch`, validaciones numéricas y entradas seguras.
- **Validaciones personalizadas**
  - Email (regex), edad, DNI, contraseña, provincia, localidad.
- **Manejo de tiempo y formato**
  - `LocalDateTime` y `DateTimeFormatter` para registrar operaciones.
- **Estética y experiencia de usuario**
  - Efectos visuales, íconos, banners, pausas controladas, ASCII art.

---

## 🧮 Ejemplo de Ejecución

🏦 BANCO ICBC ARGENTINA
Seleccione una opción:

Iniciar sesión

Crear nueva cuenta

Salir

Ver cuentas registradas (admin)

👉 Ingrese una opción: 1
Mail: eliascorti00@gmail.com
DNI: 46368352
Contraseña: Pass123
✅ Login exitoso. Bienvenido, Elías!

💰 Tu saldo actual es: $10000

---

## 🧩 Clases y Responsabilidades

| Clase           | Descripción                                                                                                         |
| --------------- | ------------------------------------------------------------------------------------------------------------------- |
| `Banco`         | Controla el flujo principal del sistema, los menús, la autenticación, las operaciones bancarias y las validaciones. |
| `Usuarios`      | Representa un cliente del banco. Contiene sus datos personales, bancarios y métodos de validación.                  |
| `Transferencia` | Modela una operación de envío de dinero entre usuarios, registrando fecha, monto, emisor y destinatario.            |
| `Prueba`        | Inicializa el banco con usuarios de ejemplo y lanza el sistema. Ideal para pruebas rápidas.                         |
| `txt`           | Juego del ahorcado. Si el jugador pierde, el banco "se borra" (efecto visual y lúdico).                             |
| `txt2`          | Representa un ataque visual de “hackeo” en ASCII. Se ejecuta después de ciertas acciones.                           |

---

## 🚀 Ejecución

### 🔹 Requisitos

- **Java JDK 17** o superior.
- **Entorno BlueJ** (ideal para proyectos académicos).

### 🔹 Ejecución desde BlueJ

1. Abrir el proyecto en BlueJ.
2. Compilar todas las clases (`Ctrl + K`).
3. Crear un objeto de la clase `Prueba`.
4. El menú del banco se ejecutará automáticamente.

---

## 🧑‍💻 Autores

**Joaquín Cavanna** — Coautor, arquitectura, validaciones, pruebas, flujo del menú y experiencia de usuario.

**Elías Corti** —   Coautor, arquitectura, lógica del sistema, documentación y diseño de interfaz por consola.

---

## 🏁 Estado del Proyecto

✅ Completado — versión estable.  
🔜 Próximas mejoras (planeadas):

- Envío de correo de verificación con Mailtrap.
- Implementación de interfaz gráfica (JavaFX).
- Persistencia de datos en archivo o base de datos local.
- Cifrado de contraseñas con SHA-256.

---

## 📜 Licencia

Este proyecto es de **uso educativo** y está protegido por derechos de autor © 2025  
**Corti & Cavanna** — Todos los derechos reservados.

---
