# LlanquihueTourApp

Autor: CAROLINA ANZA BELMAR

## Objetivo de la semana 6

Implementar una jerarquia de servicios turisticos mediante
herencia simple, reutilizando atributos y comportamientos.

## Clases de la actividad

### Paquete model

- ServicioTuristico: clase base con nombre y duracionHoras.
- RutaGastronomica: agrega numeroDeParadas.
- PaseoLacustre: agrega tipoEmbarcacion.
- ExcursionCultural: agrega lugarHistorico.

Las tres subclases extienden ServicioTuristico, llaman a su
constructor mediante super(...) y sobrescriben toString()
para mostrar su informacion completa.

### Paquete data

- GestorServicios: crea y muestra dos objetos de cada subclase.

### Paquete ui

- Main: inicia la demostracion llamando a GestorServicios.

Se conservan tambien las clases y recursos de semanas anteriores.

## Requisitos

JDK 23 e IntelliJ IDEA.

## Ejecutar la actividad

1. Abrir la carpeta LlanquihueTourApp en IntelliJ IDEA.
2. Seleccionar el JDK 23.
3. Abrir src/ui/Main.java.
4. Pulsar el triangulo verde junto a main y seleccionar Run.

## Resultado esperado

La consola muestra seis servicios:

- Dos rutas gastronomicas.
- Dos paseos lacustres.
- Dos excursiones culturales.

Cada servicio muestra nombre, duracion y su atributo especifico.
Esta demostracion no utiliza colecciones ni instanceof.

## Compilar y ejecutar desde una terminal

Desde la carpeta principal:

```text
javac -encoding UTF-8 -d build src/model/*.java src/service/*.java src/data/*.java src/ui/*.java
java -cp build ui.Main
```

## Archivos de semanas anteriores

resources/tours.txt y los archivos JAR publicados anteriormente
corresponden a la semana 5.

Para ejecutar la actividad de semana 6, utilizar ui.Main
segun las instrucciones anteriores.