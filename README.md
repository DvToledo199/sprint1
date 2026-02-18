# Sprint 1 – Tasca 1

## Description

This project contains the exercises for Sprint 1 – Tasca 1.  
The objective of this sprint is to practice core Object-Oriented Programming concepts in Java, including inheritance, polymorphism, abstract classes, interfaces, and the use of `static` and `final` modifiers.

---

# Level 1

## Exercise 1 – Musical Instruments

### Enunciat original

Estem dissenyant un programa per gestionar instruments musicals d’un grup de música. En aquest grup, hi ha tres tipus d’instruments:

- Instruments de vent
- Instruments de corda
- Instruments de percussió

Tots aquests instruments tenen dues característiques en comú: un nom i un preu. A més, tots poden tocar-se, però ho fan de maneres diferents.

També s’ha de demostrar el funcionament de la càrrega de classes en Java mitjançant un bloc estàtic.

### Implementation

An abstract class `Instrument` was created with two common attributes: `name` and `price`, and an abstract method `play()`.

Three subclasses were implemented:

- `WindInstrument`
- `StringInstrument`
- `PercussionInstrument`

Each subclass overrides the `play()` method to provide specific behavior.

A static block was added to demonstrate when the class is loaded into memory.

Polymorphism is demonstrated in the `Main` class by storing different instruments in a collection of type `Instrument` and invoking `play()` dynamically.

---

## Exercise 2 – Car

### Enunciat original

Crea una classe anomenada `Car` amb els següents atributs:

- `brand` (static final)
- `model` (static)
- `power` (final)

Afegeix un mètode estàtic `brake()` i un mètode no estàtic `accelerate()`.

Des del `main()`, crida el mètode estàtic sense crear cap objecte i el mètode no estàtic des d’una instància.

### Implementation

The `Car` class was implemented to demonstrate the difference between `static` and `final` modifiers.

- `BRAND` is declared as `static final`, meaning it is a constant shared by all instances and cannot be modified.
- `model` is declared as `static`, meaning it belongs to the class and is shared among all objects.
- `power` is declared as `final`, meaning it must be initialized in the constructor and cannot be modified afterward.

The `brake()` method is static and can be invoked without creating an object.  
The `accelerate()` method is non-static and must be called from an instance.

This exercise reinforces how class-level and instance-level members behave in Java.

---

# Level 2

## Exercise 1 – Smartphone with Multiple Functionalities

### Enunciat original

Crea una classe anomenada `Phone` amb informació bàsica sobre un telèfon: marca i model. Aquesta classe ha d’incloure un mètode per fer trucades.

Defineix dues interfícies:

- `Camera`
- `Clock`

Cada una ha de tenir un únic mètode.

Desenvolupa una classe `Smartphone` que extengui `Phone` i implementi ambdues interfícies.

Des del `main()`, crea un objecte `Smartphone` i prova totes les funcionalitats.

### Implementation

A base class `Phone` was created with attributes `brand` and `model`, and a method `call(String number)`.

Two interfaces were defined:

- `Camera`, with the method `takePhoto()`
- `Clock`, with the method `ringAlarm()`

The `Smartphone` class extends `Phone` and implements both interfaces, combining inheritance with multiple interface implementation.

From the `Main` class, a `Smartphone` object is created and its functionalities are tested:

- Making a call
- Taking a photo
- Ringing an alarm

This exercise demonstrates how a class can inherit behavior while also adopting multiple independent capabilities through interfaces.

---

## Technologies

- Java
- IntelliJ IDEA

---

## Execution

1. Compile the project.
2. Run the corresponding `Main` class inside each exercise package.

---

## Status

Level 1 – Exercise 1: Completed  
Level 1 – Exercise 2: Completed  
Level 2 – Exercise 1: Completed