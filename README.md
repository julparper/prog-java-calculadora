# Diseño de la solución.

Voy a separar el problema en dos partes:

- Clase con el main(): leer cosas por teclado (números y operación)
- Clase para realizar el cálculo. Tendrá como atributos los números y la operación e implementará el cálculo.


## Diagrama de clases

```plantuml

@startuml

class Calculadora{
    main()
}

note top of Calculadora
Leemos 2 números
Leemos la operación. Ej: "+"
Creamos el objeto Calculo
Le pedimos al objeto el resultado
Mostramos el resultado
end note


class Calculo{
    -num1:int
    -num2:int
    -operacion:Operacion

    Calculo(num1:int, num2:int, operacion:Operacion)
    calcular():int
}

note top of Calculo
Esta clase modela objetos de cálculo
que pueden implementar una suma, resta,
multiplicación o división.
El método calcular() devuelve el resultado
end note

enum Operacion{
    SUMA, RESTA, MULTIPLICACION, DIVISION
}

note top of Operacion
Esta enumeración me permite limitar
las operaciones permitidas:
SUMA, RESTA, MULTIPLICACION, DIVISION.
end note
@enduml
```
