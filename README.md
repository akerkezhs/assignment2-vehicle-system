# Vehicle Management System

## A. Project Overview
This Java program manages different types of vehicles and their drivers.
It demonstrates:
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Abstraction:** `Vehicle` is an abstract class that says what every vehicle must do.
- **Association:** every `Vehicle` can hold a `Driver`, and one driver can be used by many vehicles.

## B. Class Hierarchy
```
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck
```
`Car`, `Motorcycle` and `Truck` inherit **directly** from `Vehicle`.
`ElectricCar` inherits directly from `Car` and **indirectly** from `Vehicle`.

![UML diagram](docs/uml-diagram.png)

### Overridden methods
| Method | Purpose |
|---|---|
| `startEngine()` | Each vehicle starts in its own way |
| `stopEngine()` | Each vehicle stops in its own way |
| `displayInfo()` | Subclasses add their own details after calling `super.displayInfo()` |

### Access modifiers
| Modifier | Used for | Who can access it |
|---|---|---|
| `private` | subclass fields, `driver`, `Driver` fields | only the same class |
| `protected` | `brand`, `year` | same package and subclasses |
| default (none) | `assignDriver()`, `showDriver()` | same package only |
| `public` | classes, constructors, main methods | everyone |

### Composition and aggregation
`Vehicle` has a `Driver` field ("has-a" relationship). The driver is created outside the vehicle and passed in,
so it can exist without the vehicle and can be shared by several vehicles. Strictly, this is **aggregation**.
The task also calls it composition; in strict composition the vehicle would create and own its driver,
and then one driver could not be shared.

## C. How to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)

## E. Reflection
Inheritance made the design simpler because `brand`, `year` and `displayInfo()` are written only once in `Vehicle`.
Each subclass adds only what is different. Method overriding let every vehicle start and stop in its own way,
while the loop in `Main` treats all of them as `Vehicle` objects. Java chooses the correct method when the program runs.

The difficult part was understanding the difference between `protected` and default access.
A default member is visible only inside its package. A protected member is also visible to subclasses in other packages.
Because this project uses one package, both behave almost the same here, so the difference is not visible in the output.
