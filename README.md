# LlanquihueTourApp

Autor: CAROLINA ANZA BELMAR

## Semana 7: Polimorfismo y colecciones genericas

Se amplio la jerarquia de servicios turisticos mediante
una coleccion List<ServicioTuristico> que almacena seis objetos:
dos rutas gastronomicas, dos paseos lacustres y dos excursiones
culturales.

ServicioTuristico define mostrarInformacion().
RutaGastronomica, PaseoLacustre y ExcursionCultural sobrescriben
este metodo con @Override y muestran su informacion especifica.

GestorServicios recorre la coleccion con un for-each.
Desde una referencia ServicioTuristico se invoca
mostrarInformacion(), ejecutandose la version de cada subclase.
No se utiliza instanceof.

## Paquetes

- model: ServicioTuristico y sus tres subclases.
- data: GestorServicios, que crea y recorre la coleccion.
- ui: Main, que inicia la demostracion.

Se conservan las clases y recursos de semanas anteriores.

## Ejecutar

Requiere JDK 23.

En IntelliJ IDEA, abrir el proyecto LlanquihueTourApp,
seleccionar JDK 23 y ejecutar src/ui/Main.java.

Desde una terminal en la carpeta principal:

```text
javac -encoding UTF-8 -d build src/model/*.java src/service/*.java src/data/*.java src/ui/*.java
java -cp build ui.Main
```

## Resultado esperado

Se muestran seis servicios con nombre, duracion y los datos
especificos de cada subclase.

Los archivos JAR anteriores corresponden a la semana 5.
Para esta actividad se debe ejecutar ui.Main desde el codigo
actualizado o compilar siguiendo las instrucciones anteriores.