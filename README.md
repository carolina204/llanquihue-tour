# LlanquihueTourApp

Autor: CAROLINA ANZA BELMAR

## Semana 8

Aplicacion Java con interfaz grafica para registrar y visualizar
servicios turisticos de Llanquihue Tour.

Integra herencia, interfaces, polimorfismo, colecciones genericas
y diferenciacion de tipos mediante instanceof.

## Clases e interfaz

### Paquete model

- ServicioTuristico: superclase con nombre y duracion.
- Registrable: interfaz que declara String mostrarResumen().
- RutaGastronomica: agrega numero de paradas.
- PaseoLacustre: agrega tipo de embarcacion.
- ExcursionCultural: agrega lugar historico.

Las tres subclases heredan de ServicioTuristico e implementan
Registrable, proporcionando su propio mostrarResumen().

### Paquete data

- GestorEntidades: almacena objetos en un ArrayList<Registrable>.
  Recorre la coleccion e invoca mostrarResumen() de forma
  polimorfica. Usa instanceof para identificar cada tipo y
  agregar informacion especifica.

### Paquete ui

- VentanaServicios: utiliza JOptionPane para ingresar datos y
  mostrar registros.
- Main: inicia la interfaz grafica mediante SwingUtilities.

Se conservan clases y recursos de semanas anteriores.

## Funcionalidades

- Registrar rutas gastronomicas.
- Registrar paseos lacustres.
- Registrar excursiones culturales.
- Mostrar todos los registros.
- Validar campos obligatorios y valores numericos.
- Cancelar el ingreso y salir del programa.

Los registros se mantienen en memoria durante la ejecucion.
Al cerrar el programa, se eliminan. No se utiliza persistencia.

## Requisitos

JDK 23 e IntelliJ IDEA.
Se necesita un entorno de escritorio para mostrar las ventanas.

## Ejecutar en IntelliJ IDEA

1. Abrir la carpeta LlanquihueTourApp.
2. Configurar el JDK 23.
3. Abrir src/ui/Main.java.
4. Pulsar el triangulo verde junto al metodo main.
5. Utilizar el menu para registrar y visualizar servicios.

Ejecutar Main una sola vez y registrar los distintos servicios
desde el mismo menu.

## Compilar y ejecutar desde una terminal

Desde la carpeta principal del proyecto:

```text
javac -encoding UTF-8 -d build src/model/*.java src/service/*.java src/data/*.java src/ui/*.java
java -cp build ui.Main
```

## Prueba realizada

Se registraron y visualizaron juntos:

- Ruta: Sabores del Lago, 3.5 horas, 4 paradas.
- Paseo: Atardecer, 1.5 horas, Lancha.
- Excursion: Historia de Frutillar, 2 horas, Museo Colonial.

La ventana muestra el resumen de cada objeto y la informacion
especifica obtenida al diferenciar su tipo con instanceof.

## Archivos anteriores

Los archivos JAR de la semana 5 corresponden a una version anterior.
Para probar la semana 8, ejecutar el codigo actualizado mediante
ui.Main siguiendo las instrucciones de este documento.