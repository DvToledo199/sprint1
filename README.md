# Sprint 1 – Tasca 1

## Ejercicio 1 – Instrumentos Musicales

### Descripción:

#### En este ejercicio creamos tres clases hijas que heredan de la clase abstracta Instrument.
Para practicar el polimorfismo, utilizamos un método play que se implementa de forma diferente en cada clase hija.
Por último, añadimos un bloque static sencillo en la clase abstracta para comprobar cuándo se carga la clase.

## Ejercicio 2 – Car

### Descripcíon:

### En este ejercicio trabajamos con los modificadores static y final para entender la diferencia entre atributos y métodos de clase y de objeto.

La clase Car contiene atributos static que pertenecen a la clase y atributos final que no pueden modificarse. El atributo power se inicializa en el constructor porque pertenece a cada objeto.

También se implementa un método static y un método no static para ver la diferencia en cómo se llaman desde el método main.

## Ejercicio 1 – nivel 2 – Smartphone

En este ejercicio se combina la herencia de clases con la implementación de interfaces.  
Se crea una clase base `Phone` con los atributos comunes de un teléfono y un método para realizar llamadas.

Además, se definen dos interfaces (`Camera` y `Clock`) que representan funcionalidades independientes, como hacer una foto o activar una alarma.

La clase `Smartphone` hereda de `Phone` e implementa ambas interfaces, demostrando cómo un mismo objeto puede tener múltiples comportamientos.  
Desde el método `main` se crea un objeto `Smartphone` y se prueban todas sus funcionalidades.
