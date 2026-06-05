![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🏔️ Llanquihue Tour – Sistema de Gestión de Personas

## 👤 Autor del proyecto

- **Nombre completo:** Jaime Andrés Esquerra Jara
- **Sección:** PRY2202 - 24613390
- **Carrera:** Analista Programador
- **Sede:** Duoc UC Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad de la Semana 3 de la asignatura *Desarrollo Orientado a Objetos I*. Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es modelar las personas vinculadas a la agencia de turismo **Llanquihue Tour**, ubicada en la Región de Los Lagos.

El sistema aplica los principios de encapsulamiento, composición y herencia para representar de forma estructurada a los empleados de la agencia, incluyendo sus datos personales, de contacto y dirección.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── app/
│   └── Main.java          # Clase principal que ejecuta el sistema
└── model/
    ├── Direccion.java      # Representa una dirección con región, comuna, calle y número
    ├── Persona.java        # Clase base con datos generales de una persona
    └── Empleado.java       # Hereda de Persona y agrega datos laborales (cargo, sueldo)
```

### Relaciones entre clases

- **Composición:** `Persona` contiene un objeto `Direccion` como atributo.
- **Herencia:** `Empleado` extiende `Persona` mediante `extends`.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Jaim3squerra/DuocUC-Llanquihue-Tour
```

2. Abre el proyecto en IntelliJ IDEA.
3. Ejecuta el archivo `Main.java` desde el paquete `app`.
4. Los datos de los empleados se mostrarán por consola.

---

**Repositorio GitHub:** *https://github.com/Jaim3squerra/DuocUC-Llanquihue-Tour*

**Fecha de entrega:** Junio 2026

---

© Duoc UC | Desarrollo Orientado a Objetos I