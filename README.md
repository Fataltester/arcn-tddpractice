## Proyecto: tdd-java-lab – FizzBuzz con TDD
### Juan David Martínez Mendez

Este repositorio contiene una pequeña aplicación Java que implementa la clásica lógica del **FizzBuzz** junto con un conjunto de pruebas unitarias desarrolladas mediante la práctica de **Desarrollo Orientado por Pruebas (TDD)**.

### 📁 Estructura relevante

```
tdd-java-lab/
	├─ src/main/java/com/example/solid/FizzBuzz.java    # implementación de la lógica
	└─ src/test/java/com/example/solid/FizzBuzzTest.java # pruebas unitarias de JUnit
```

### ✓ Lo realizado

- Implementada la clase `FizzBuzz` con método estático `fizzbuzz(int n)`.
	- Valida que el número `n` sea positivo.
	- Devuelve `"Fizz"` si es múltiplo de 3, `"Buzz"` si es múltiplo de 5, y `"FizzBuzz"` si lo es de ambos.
	- Si no aplica ninguna regla, retorna el número como cadena.
	- Si el valor no es positivo, devuelve el mensaje `"Number is not positive"`.
- Se crearon métodos auxiliares privados para facilitar validaciones (`MultipleOfThree`, `MultipleOfFive`, `positiveValidation`).
- La clase `FizzBuzzTest` contiene casos que cubren:
	- Números positivos que cumplan cada condición (3, 5, 15, 7, etc.).
	- Comportamiento ante un número no positivo.
	- Se utiliza JUnit 5 para las aserciones.

### 🔁 Conceptos y buenas prácticas de TDD aplicados

1. **Red - Green - Refactor**: las pruebas se escribieron primero (aunque el código final está en el repositorio, la intención del ejercicio es demostrar el ciclo TDD). Primero fallaban, luego se escribió la implementación mínima para pasar, y finalmente se limpiaron las funciones auxiliares.
2. **Pequeños pasos**: cada caso de prueba se añadió de forma incremental (e.g., primero múltiplos de 3, luego de 5, luego combinación, etc.), permitiendo un crecimiento controlado del código.
3. **Aislamiento**: las pruebas son deterministas y no dependen de estado global ni de otras clases. Cada método prueba un solo comportamiento.
4. **Nombres descriptivos**: tanto las pruebas (`returnsFizzWhenMultipleOfThree`, etc.) como los métodos de la clase reflejan claramente su propósito.
5. **Principio de responsabilidad única**: la clase `FizzBuzz` tiene una única razón para cambiar —la lógica de conversión— y los métodos auxiliares encapsulan decisiones simples.
6. **Uso de herramientas de build**: el proyecto está configurado con Maven (`pom.xml`), permitiendo ejecutar `mvn test` para correr las pruebas.

> **Nota**: este ejercicio es ideal para practicar el flujo TDD en Java y entender cómo las pruebas pueden guiar una implementación sencilla pero robusta.

### 🛠 Cómo ejecutar

```bash
cd tdd-java-lab
mvn clean test
```

