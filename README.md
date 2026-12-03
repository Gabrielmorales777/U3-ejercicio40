# U3-ejercicio40
# Jerarquía de Inmuebles y Tasación Inmobiliaria

## Objetivo principal del ejercicio

Desarrollar un sistema en Java que represente diferentes tipos de inmuebles mediante herencia, reutilizando atributos y métodos comunes y especializando el cálculo de tasación comercial según las características de cada propiedad.

## Descripción

Se creó una clase base llamada `Inmueble`, que contiene los atributos dirección, superficie en metros cuadrados y precio base por metro cuadrado.

A partir de esta clase se desarrollaron tres clases hijas:

- `Casa`: incorpora superficie de patio y cantidad de plantas.
- `Departamento`: incorpora expensas mensuales y piso de ubicación.
- `LocalComercial`: incorpora vidriera a la calle y zonificación municipal.

Cada clase hija sobrescribe el método `calcularTasacion()` para aplicar factores de valoración particulares según sus características.

Se utilizó `ArrayList<Inmueble>` para almacenar y administrar diferentes propiedades mediante polimorfismo.

## Conceptos aplicados

- Herencia.
- Encapsulamiento.
- Constructores.
- Sobrescritura de métodos.
- Uso de `super`.
- Polimorfismo.
- Colecciones con `ArrayList`.

## Resultado

El programa permite registrar inmuebles de distintas categorías, calcular sus tasaciones comerciales y mostrar un resumen con el valor total de la cartera inmobiliaria.

Los factores de valoración utilizados son ficticios y tienen fines educativos.

![U3 ejercicio40](U3%20ejercicio40.png)
