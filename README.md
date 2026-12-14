# 🧠 Evaluacion Formativa Seman 7 "Polimorfismo y Colecciones Genéricas" – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Daniel Madrid Pérez
- **Sección:** DOO1
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema

**Llanquihue Tour** es una aplicación de escritorio diseñada para apoyar la gestión operativa de una agencia de turismo en la Región de Los Lagos. El sistema permite centralizar la información de clientes, servicios y recursos de trabajo en un solo lugar:

* **Gestión de clientes:** Carga la nómina de clientes agendados, muestra sus datos principales y permite filtrar rápidamente a los clientes de nacionalidad chilena.
* **Catálogo de servicios turísticos:** Organiza y despliega la oferta disponible de la agencia, incluyendo rutas gastronómicas, excursiones culturales y paseos lacustres.
* **Registro y control de recursos:** Cuenta con una ventana gráfica intuitiva para ingresar nuevos guías turísticos, vehículos y colaboradores externos, validando que no falten datos ni se ingresen valores incorrectos.
* **Consultas y reportes operativos:** Permite visualizar un resumen general de todos los registros o generar un reporte detallado con recomendaciones de asignación según cada tipo de recurso (disponibilidad de guías por experiencia, capacidad de los vehículos y coordinación con proveedores externos).
## 🧱 Estructura general del proyecto

```text
src/main/
├── java/cl/duoc/llanquihuetour/
│   ├── model/          # Entidades del dominio, herencia, composición e interfaz Registrable
│   │   ├── Persona.java
│   │   ├── Cliente.java
│   │   ├── Direccion.java
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── ExcursionCultural.java
│   │   ├── PaseoLacustre.java
│   │   ├── Registrable.java
│   │   ├── GuiaTuristico.java
│   │   ├── ColaboradorExterno.java
│   │   └── Vehiculo.java
│   ├── data/           # Carga de datos y gestión de colecciones polimórficas
│   │   ├── GestorDatos.java
│   │   ├── GestorServicios.java
│   │   └── GestorEntidades.java
│   ├── service/        # Reglas de negocio y filtros desacoplados de la vista
│   │   └── GestorClientes.java
│   ├── util/           # Validaciones centralizadas y reutilizables
│   │   └── Validador.java
│   └── ui/             # Punto de entrada e interfaz gráfica (Java Swing)
│       ├── Main.java
│       └── VentanaPrincipal.java
└── resources/
    └── clientes.txt    # Archivo de entrada con registros de clientes
   ``` 
Abrir el proyecto utilizando el entorno de desarrollo IntelliJ IDEA.

Asegurarse de que el archivo clientes.txt se encuentre correctamente posicionado dentro de la carpeta src/resources/.

Navegar hasta la ruta: src > cl.duoc.llanquihuetour > ui > Main.java.

Hacer clic derecho sobre el archivo Main.java y seleccionar la opción "Run 'Main.main()'" o utilizar el botón de reproducción (Play) ubicado junto a la declaración de la clase.

Los resultados de la carga de datos y los filtros aplicados se mostrarán directamente en la consola integrada del IDE.

