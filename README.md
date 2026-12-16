<p align="center">
  <img src="docs/pdf/logo-unal.png" alt="Escudo UNAL" width="180">
</p>

# Programación Orientada a Objetos (2026-2S)

## Datos de la Entrega
- **Universidad:** Universidad Nacional de Colombia — Facultad de Minas
- **Actividad:** Actividad 5 - Cuadros de Diálogo y Gestión de Contenidos
- **Estudiante:** José Alejandro Gómez Berrío
- **Docente:** Walter Hugo Arboleda Mazo
- **Fecha de entrega:** 15 de diciembre de 2026

---

## Descripción del Proyecto
Este repositorio contiene la implementación en **Java** con interfaz gráfica de usuario (**Swing**) de los ejercicios **8.4** y **8.5** programados para la **Actividad 5**, separando la lógica de negocio (`ex84.logic`, `ex85.logic`) de la interfaz gráfica (`ex84.gui`, `ex85.gui`), junto con los diagramas UML de clases y casos de uso, capturas de ejecución y el informe consolidado en PDF.

---

## Estructura del Repositorio
- **`activity5.poo/`**: Proyecto en Apache NetBeans con el código fuente en `src/` (`ex84.logic`, `ex84.gui`, `ex85.logic`, `ex85.gui`) y la configuración del proyecto.
- **`docs/pdf/`**: Informe consolidado en PDF (`activity-5.pdf`).
- **`docs/uml/`**: Diagramas UML de clases y casos de uso y capturas de interfaz agrupadas en `ex1/` y `ex2/`.
- **`docs/logo-unal.png`**: Recurso gráfico del encabezado del documento y del repositorio.

---

## Ejercicios Desarrollados

| # | Ejercicio | Clases Principales | Descripción General |
|---|---|---|---|
| 1 | Ejercicio 8.4 (Pág. 517) — Cuadros de Diálogo (Nómina) | `Employee`, `EmployeeList`, `PositionType`, `GenderType`, `MainWindow`, `AddEmployeeWindow`, `PayrollWindow`, `Main` | Gestión de empleados con selección de cargo y género, cálculo de salario mensual y nómina total, visualización en tabla (`JTable`) y exportación a `Nomina.txt` mediante `JFileChooser`. |
| 2 | Ejercicio 8.5 (Pág. 546) — Gestión de Contenidos (Hotel) | `Guest`, `Room`, `Hotel`, `HotelMainWindow`, `RoomsWindow`, `CheckInWindow`, `CheckOutWindow`, `HotelApp` | Control de 10 habitaciones (habitaciones 1–5 a `$120,000/día` y 6–10 a `$160,000/día`), registro de ingreso (`yyyy-MM-dd`), cálculo de días de estadía y total a pagar, y liberación de habitación al registrar salida. |

---

## Herramientas Utilizadas
- **Lenguaje:** Java (JDK 27).
- **IDE Utilizado:** Apache NetBeans.
- **Interfaz Gráfica:** Java Swing (`javax.swing`).
- **Herramienta UML:** Visual Paradigm.
