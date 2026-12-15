# VetCare — Sistema de Gestión Veterinaria

Aplicación de escritorio desarrollada en Java 21, JavaFX y MySQL utilizando arquitectura MVC, patrón DAO/Repository y programación orientada a objetos.

## Estructura del Proyecto
- **Modelo (`cl.duoc.vetcare.model`):** Jerarquía con clase abstracta `Mascota`, subclases `Perro` y `Gato`, e interfaz `Vacunable`.
- **Persistencia (`cl.duoc.vetcare.dao` y `Repository`):** Patrón DAO/Repository con sentencias parametrizadas JDBC sobre MySQL.
- **Interfaz Gráfica (`cl.duoc.vetcare.controller`):** Vistas FXML con estilos CSS, filtrado dinámico en tiempo real y vista modal de detalle.

## Requisitos y Ejecución
1. Ejecutar el script `database/scriptvetcare.sql` en MySQL Workbench para crear la base de datos `vetcare`.
2. Verificar credenciales de conexión en `ConexionBD.java`.
3. Ejecutar el proyecto mediante Maven (`mvn javafx:run` o desde `App.java`).
