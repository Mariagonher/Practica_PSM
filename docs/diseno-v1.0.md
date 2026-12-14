\# Diseño v1.0 - Ahorcado



\## Clases

\- Palabras: catálogo de palabras predefinidas. Método elegirAleatoria().

\- Partida: guarda la palabra secreta, las letras acertadas, los fallos y el máximo (6).

&#x20; - intentarLetra(char): devuelve si acierta o falla.

&#x20; - mostrarPalabra(): devuelve la palabra con guiones, p. ej. "\_ a \_ a".

&#x20; - ganada() y perdida(): indican si ha terminado.

\- Ahorcado (dibujo): muestra el dibujo según el número de fallos (0 a 6).

\- Main: bucle del juego en consola.



\## Flujo

1\. Main crea una Partida con una palabra de Palabras.

2\. Mientras no esté ganada ni perdida: mostrar palabra y dibujo, pedir una letra, actualizar la Partida.

3\. Al terminar, informar de victoria o derrota.



\## Historias de usuario

\- #2 Seleccionar palabra y mostrar guiones: Palabras y Partida.mostrarPalabra().

\- #3 Introducir letras: Partida.intentarLetra() y lectura en Main.

\- #4 Errores y ahorcado: contador de fallos y clase de dibujo.

\- #5 Victoria o derrota: ganada(), perdida() y mensajes en Main.

