# 🧠 Evaluacion Formativa Seman 7 "Polimorfismo y Colecciones Genéricas" – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Daniel Madrid Pérez
- **Sección:** DOO1
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema
Proyecto que inicia la digitalización para Llanquihue Tour para poder organizar sus reservas turísticas y gestionar clientes. La aplicación automatiza la carga de datos leyendo un archivo de texto plano (`clientes.txt`), estructura la información en objetos mediante Programación Orientada a Objetos, y aplica validaciones y filtros dinámicos.
Esta semana se amplió LlanquihueTourApp incorporando una jerarquía de clases con herencia simple (extends) para modelar los distintos servicios turísticos ofrecidos
---
Se incorporó el método mostrarInformacion() con una implementación base en la superclase ServicioTuristico.
Se sobrescribió mostrarInformacion() utilizando la anotación @Override en las subclases RutaGastronomica, PaseoLacustre y ExcursionCultural para desplegar los atributos específicos de cada servicio.
GestorServicios declara y retorna una colección List<ServicioTuristico> con 6 servicios turísticos instanciados manualmente (2 de cada subclase).
## 🧱 Estructura general del proyecto

```text
src/main/
├── java/cl/duoc/llanquihuetour/
│   ├── model/
│   │   ├── Direccion.java          # Entidad de dirección (composición)
│   │   ├── Persona.java            # Superclase base con atributos comunes de persona
│   │   ├── Cliente.java            # Subclase que hereda de Persona
│   │   ├── ServicioTuristico.java  # Superclase con nombre y duracionHoras
│   │   ├── RutaGastronomica.java   # Subclase con numeroDeParadas
│   │   ├── PaseoLacustre.java      # Subclase con tipoEmbarcacion
│   │   └── ExcursionCultural.java  # Subclase con lugarHistorico
│   ├── data/
│   │   ├── GestorDatos.java        # Lectura UTF-8 de clientes.txt, control de errores y duplicados
│   │   └── GestorServicios.java    # Instanciación de servicios turísticos 
│   ├── service/
│   │   └── GestorClientes.java     # Lógica de negocio (listado y filtrado por nacionalidad)
│   ├── util/
│   │   └── Validador.java          # Reglas de validación reutilizables centralizadas
│   └── ui/
│       └── Main.java               # Punto de entrada y coordinación por consola
└── resources/
    └── clientes.txt                # Archivo fuente de datos de clientes
   ``` 
Abrir el proyecto utilizando el entorno de desarrollo IntelliJ IDEA.

Asegurarse de que el archivo clientes.txt se encuentre correctamente posicionado dentro de la carpeta src/resources/.

Navegar hasta la ruta: src > cl.duoc.llanquihuetour > ui > Main.java.

Hacer clic derecho sobre el archivo Main.java y seleccionar la opción "Run 'Main.main()'" o utilizar el botón de reproducción (Play) ubicado junto a la declaración de la clase.

Los resultados de la carga de datos y los filtros aplicados se mostrarán directamente en la consola integrada del IDE.

