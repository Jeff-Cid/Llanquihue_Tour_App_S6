# Llanquihue Tour App - Semana 6

## Descripción
Aplicación de consola en Java para la agencia de turismo Llanquihue Tour. Mantiene la carga y búsqueda de los clientes desde un archivo de texto (semana anterior), y esta semana incorpora una jerarquía de clases con herencia simple para representar los distintos servicios turísticos de la agencia.

## Objetivo de la semana
Implementar una clase base `ServicioTuristico` con atributos comunes y subclases que extienden su funcionalidad, aplicando atributos heredados, uso de `super(...)` en los constructores y sobreescritura del método `toString()`, manteniendo la organización modular del proyecto.

## Paquetes y clases
- **model**:
  - `ServicioTuristico` (superclase): atributos `nombre` y `duracionHoras`.
  - `RutaGastronomica` (hereda de ServicioTuristico): atributo `numeroDeParadas`.
  - `PaseoLacustre` (hereda de ServicioTuristico): atributo `tipoEmbarcacion`.
  - `ExcursionCultural` (hereda de ServicioTuristico): atributo `lugarHistorico`.
  - `Persona` (clase base), `Cliente` (hereda de Persona), `Rut` y `Direccion`, de semanas anteriores. Persona usa composición: contiene un objeto `Rut` y un objeto `Direccion`.
- **data**:
  - `GestorServicios`: crea dos objetos de prueba de cada subclase.
  - `GestorDatos`: lee `clientes.txt`, crea los objetos, los guarda en un `ArrayList<Cliente>` y ofrece métodos para mostrar y buscar.
- **util**: `Validador` con validaciones reutilizables (texto vacío, número y correo).
- **ui**: `Main`, clase principal que ejecuta el programa y muestra los resultados.

## Archivo de datos
`src/main/resources/clientes.txt`, una línea por cliente con 11 campos separados por `;`:

`nombre;apellido;rut;teléfono;correo;calle;numero;ciudad;región;nacionalidad;idiomas`

Las líneas con errores (RUT inválido, datos faltantes o teléfono no numérico) se informan
por consola y se omiten, sin detener el programa.

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir la clase `Main`, dentro del package `ui`.
3. Presionar el botón verde (Run) junto a `public static void main`.
4. En la consola se muestran los clientes y, al final, los servicios turísticos con su información completa (método `toString()`).


## Autor
Jefferson Cid Aravena 

Desarrollo Orientado a Objetos I - DuocUC