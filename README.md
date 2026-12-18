# FizzBuzz Kata

Implementación en Java de la kata [FizzBuzz de Coding Dojo](https://codingdojo.org/kata/FizzBuzz/), incluyendo las dos etapas del ejercicio.

## Requisitos

- **Java JDK 21**
- **Apache Maven** (probado con Maven 3.9)

## Reglas

El programa recorre los números del **1 al 100** y muestra el resultado de cada etapa.

### Stage 1

- Si el número es divisible entre 3, devuelve `Fizz`.
- Si es divisible entre 5, devuelve `Buzz`.
- Si es divisible entre 3 y 5, devuelve `FizzBuzz`.
- En cualquier otro caso, devuelve el número como texto.

### Stage 2

Se mantienen las reglas de divisibilidad de Stage 1 y se añaden otras dos:

- Si el número **contiene el dígito 3**, se añade `Fizz`.
- Si el número **contiene el dígito 5**, se añade `Buzz`.

Las condiciones son acumulativas. Para que el resultado sea consistente, se concatenan primero todas las coincidencias de `Fizz` y después las de `Buzz`. La presencia de un dígito se cuenta una sola vez, aunque aparezca repetido (por ejemplo, en `33`).

| Número | Stage 1 | Stage 2 |
|---|---|---|
| `3` | `Fizz` | `FizzFizz` |
| `5` | `Buzz` | `BuzzBuzz` |
| `15` | `FizzBuzz` | `FizzBuzzBuzz` |
| `30` | `FizzBuzz` | `FizzFizzBuzz` |
| `33` | `Fizz` | `FizzFizz` |
| `35` | `Buzz` | `FizzBuzzBuzz` |
| `53` | `53` | `FizzBuzz` |

## Compilación y ejecución

Desde la carpeta raíz del proyecto:

```bash
mvn clean compile
java -cp target/classes com.miguel.App
```

La aplicación muestra primero los 100 resultados de **Stage 1** y, a continuación, los 100 de **Stage 2**.

## Pruebas unitarias

Las pruebas están implementadas con **JUnit 5** y comprueban casos de divisibilidad, presencia de dígitos, reglas combinadas y números sin coincidencias.

Para ejecutarlas:

```bash
mvn clean test
```

## Decisiones de implementación

- La lógica de cada etapa está en un método independiente (`fizzBuzzStage1` y `fizzBuzzStage2`) para facilitar su lectura y comprobación.
- La lógica está separada de la impresión en consola, lo que permite probar cada método sin ejecutar `App`.
- En Stage 2 se comprueba la presencia de los dígitos, no cuántas veces aparecen.
- El rango de **1 a 100** se establece en `App` para la ejecución del programa. Sin embargo, los métodos de ambos stages pueden procesar números mayores de 100, ya que reciben cada número individualmente y aplican las reglas correspondientes.
