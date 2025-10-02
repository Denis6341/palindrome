# 📖 Palindrome Checker – Java

Este proyecto es una pequeña aplicación en **Java** que permite comprobar si una palabra o frase es un **palíndromo**.  

🔎 Un **palíndromo** es una cadena que se lee igual de izquierda a derecha que de derecha a izquierda.  

Ejemplos:  
- `Oso` → ✅  
- `Anita lava la tina` → ✅  
- `Hola` → ❌  

---

## 🚀 Características
- ✅ Ignora mayúsculas y minúsculas  
- ✅ Ignora espacios en blanco  
- ✅ Devuelve `true` si la cadena es palíndromo, `false` en caso contrario  
- ✅ Incluye **pruebas unitarias** con **JUnit 5**  

---

## 🛠️ Tecnologías utilizadas
- ☕ **Java 21** (compatible desde Java 8+)  
- 🧪 **JUnit 5** para pruebas unitarias  
- 💻 IDE recomendado: **Spring Tool Suite 4 / Eclipse**  

---

## 📂 Estructura del proyecto
src/

└── org.generation/

├── Palindrome.java # Clase principal con la lógica del palíndromo

└── PalindromeTest.java # Clase de pruebas unitarias con JUnit

---

## 💻 Uso
Ejemplo de ejecución en `main` (opcional):

`
public static void main(String[] args) {
    Palindrome p = new Palindrome();
    System.out.println(p.isPalindrome("Oso"));                // true
    System.out.println(p.isPalindrome("Hola"));               // false
    System.out.println(p.isPalindrome("Anita lava la tina")); // true
}`

---

## ✅ Pruebas
El proyecto incluye la clase PalindromeTest con pruebas unitarias.

Para ejecutarlas en STS4/Eclipse:

Haz clic derecho sobre PalindromeTest.java.

Selecciona Run As → JUnit Test.

Verás los resultados en la vista de JUnit (verde = éxito, rojo = error).

Ejemplo de prueba incluida:

``
@Test
void palindromeTest() {
    assertEquals(true, palindrome.isPalindrome("Oso"));
    assertEquals(false, palindrome.isPalindrome("Hola"));
    assertEquals(true, palindrome.isPalindrome("Anita lava la tina"));
}
``

---

## 📌 Próximas mejoras
➖ Ignorar signos de puntuación (., ,, !, etc.)

🔡 Normalizar acentos (á, é, í, …)

🖥️ Crear una interfaz de consola o gráfica

---

## 👩‍💻 Autor
Creado con ❤️ por Denisse González

Proyecto realizado como práctica en Java para reforzar:

Manipulación de cadenas (String)

Uso de StringBuilder

Pruebas unitarias con JUnit
