Arcade Breakout en Java

Este es mi proyecto de videojuego arcade hecho en Java usando Java Swing para la interfaz gráfica. Todo el código está en la carpeta `juego/` y las puntuaciones de los jugadores se guardan en un archivo binario (`scores.dat`) para que no se borren al cerrar el programa.

¿De qué trata el juego?
Es un clon sencillo de *Breakout*/*Arkanoid*: tienes una paleta abajo y una pelota que va rebotando. La idea es romper todos los bloques de arriba sin que se te caiga la pelota. Cada bloque que rompes suma 100 puntos y empiezas con 3 vidas. Cuando ganas o pierdes te pide tu nombre para guardar el puntaje en la tabla.

Controles
- Flecha izquierda / A**: Mover la paleta a la izquierda
- Flecha derecha / D**: Mover la paleta a la derecha
- Espacio: Empezar a jugar o volver a jugar cuando termina la partida

¿Qué hay en cada archivo?
- `Main.java`: Arranca la ventana del juego y conecta todo.
- `GamePanel.java`: Dibuja la pantalla (bloques, pelota, paleta, vidas, puntaje y el top de puntajes).
- `GameController.java`: Maneja el movimiento, las colisiones, las vidas y las teclas.
- `ScoreEntry.java`: Guarda los datos de cada puntaje (nombre y puntos) y los ordena de mayor a menor.
- `ScoreManager.java`: Se encarga de leer y escribir la tabla en el archivo binario `scores.dat`.
- `scores.dat`: Archivo binario donde se guardan las puntuaciones.

Cómo compilar y correr
Entra a la carpeta `juego/` desde la terminal y ejecuta:

```bash
javac *.java
java Main
