# ParqueFauna

Aplicación de consola en Java orientada a objetos para gestionar el registro, clasificación, actividades, alimentación, descanso, duplicación, eliminación y estadísticas de animales en un parque de fauna.

## Estructura del proyecto

- `src/app/Main.java`: menú interactivo por consola y lectura validada de datos del usuario.
- `src/contratos/`: interfaces de capacidades (`Volador`, `Nadador`, `Caminante`, `Trepador`, `Corredor`, `Buceador`).
- `src/modelo/`: clase abstracta `Animal`, clases intermedias abstractas y clases concretas de especies.
- `src/servicios/ParqueFauna.java`: gestión de colecciones (`HashMap` por ID, lista general y listas por capacidad) y operaciones del parque.
- `diagramas/UML.png`: diagrama de clases UML del sistema.
- `documentacion/matriz_capacidades.csv`: matriz de especies y capacidades implementadas.
- `documentacion/pruebas.md`: plan y bitácora de pruebas ejecutadas.

## Cómo compilar y ejecutar

1. Abre el proyecto en tu IDE (por ejemplo, IntelliJ IDEA) o compila desde terminal asegurándote de usar un JDK compatible con el nivel de lenguaje del proyecto.
2. Ejecuta la clase `app.Main`.
3. Navega por las opciones del menú en consola para registrar, consultar, modificar, eliminar, duplicar y operar animales.

## Preguntas 

### 1. ¿Qué ventajas aporta la herencia multinivel en el modelo?
Agrupa atributos y métodos compartidos en clases intermedias para evitar repetir código y mantener Animal limpio.
### 2. ¿Por qué las capacidades se modelan como interfaces y no como métodos en `Animal`?
Porque se combinan libremente entre especies de distintas ramas sin obligar a todos los animales a tener los mismos métodos.
### 3. ¿Cuál es la diferencia práctica entre `extends` e `implements` en este proyecto?
Extends hereda de una sola clase base; implements obliga a cumplir uno o más contratos de interfaz.
### 4. ¿Por qué un mismo animal puede estar presente en varias colecciones de `ParqueFauna`?
Porque cada colección cumple un propósito distinto: `animalesPorId` permite ubicarlo rápidamente por su identificador único, `animales` mantiene el listado general del parque y cada lista por capacidad agrupa a quienes implementan esa interfaz.

### 5. ¿Qué ventaja ofrece el retorno covariante en el método `copia()`?
Hace que al clonar un animal te devuelva directamente ese mismo tipo de animal sin tener que convertirlo después.
### 6. ¿Por qué se debe comprobar con `instanceof` antes de hacer un casting?
Evita ClassCastException en ejecución y permite avisar cuando el animal no soporta esa capacidad.
### 7. ¿Qué ventajas tiene usar `HashMap` frente a `ArrayList` al buscar por ID?
HashMap va directo al ID ya que busca por claves, mientras que ArrayList revisa uno por uno desde el inicio.
### 8. ¿Cómo se puede añadir una nueva especie sin modificar las clases existentes?
Se crea una nueva clase en `src/modelo` que extienda la clase intermedia correspondiente, implemente las interfaces de capacidad que le correspondan y defina los métodos abstractos heredados (`emitirSonido()`, `obtenerTipoAnimal()` y `copia()`), integrándola luego en el menú de registro para poder instanciarla.