# Matriz de pruebas - Hangman


| # | Condiciones iniciales | Acción | Resultado esperado | Resultado observado | Evidencia |
|---|---|---|---|---|---|
| 1 | `palabras.txt` con una sola palabra: `banana` | Nombre "Sara" → Nueva Partida → teclear `a` | 6 casillas vacías; luego `_ A _ A _ A` y "La letra A aparece 3 veces." | Se muestran las casillas tal que<br/> _ A _ A _ A | Pruebas/Test1.mov, minuto 00:24|
| 2 | Partida en curso, intentos 6 de 6 | Teclear una letra que no está (`x`) | Intentos pasan a 5 de 6, mensaje "no está en la palabra" | Se reduce en 1 los intentos restantes al presionar x | Pruebas/Test1.mov, minuto 00:27 |
| 3 | La misma partida (5 de 6) | Teclear otra vez `x` | "Ya probaste la letra X", siguen 5 de 6 | Mensaje cambió a "Ya presionaste X" | Pruebas/Test1.mov, minuto 00:31 |
| 4 | La misma partida (5 de 6) | Teclear `5` o `?` | "Dato inválido", siguen 5 de 6 | Mensaje cambió a "Dato Inválido" | Pruebas/Test1.mov, minuto 00:33|
| 5 | Partida en curso | Adivinar todas las letras | "Victoria", palabra revelada, 1 línea nueva en `historial.txt` | Se agregó registro a historial.txt de la partida ganada | Pruebas/Test2.mov, minuto 00:20 -> 00:31 |
| 6 | Partida terminada en Victoria | Teclear otra letra | No cambia nada y no se agrega otra línea al historial | No se agregó linea nueva a historial.txt | Pruebas/Test2.mov, minuto 00:46 -> 01:08 |
| 7 | Partida en curso | Cometer 6 errores | "Derrota", palabra revelada, intentos 0 de 6, 1 línea nueva | Se registró partida perdida en historial.txt (verificado usando boton "Ver Historial") | Pruebas/Test3.mov, minuto 00:08 -> 00:24 |
| 8 | Partida terminada en Derrota | Teclear otra letra | No cambia nada y no se agrega otra línea al historial | Se tecleó pero no se agregaron líneas a historial.txt | Pruebas/Test3.mov, minuto 00:24 -> 00:36 |
| 9 | Se terminaron 2 partidas | Ver Historial | Aparecen las 2 líneas y se conserva la primera | se registraron las 2 partidas, Victoria y Derrota, todo en orden | Pruebas/Test4.mov, video entero |
| 10 | `historial.txt` no existe (borrarlo) | Ver Historial | "No hay partidas guardadas." | Alerta con mensaje "No hay partidas guardadas" | Pruebas/Test5.mov, video entero |
| 11 | Campo nombre vacío o solo espacios | Nueva Partida | "Escribe el nombre del jugador.", no inicia | No se pudo iniciar partida | Pruebas/Test5.mov, video entero |
| 12 | Nombre `Ana,Maria` | Nueva Partida | "El nombre no puede tener comas.", no inicia | Mensaje "El nombre no puede tener comas" | Pruebas/Test7.mov, video entero |
| 13 | `palabras.txt` renombrado (no existe) | Nueva Partida | "No se encontró el archivo palabras.txt", se puede reintentar | Mensaje "No se encontró el archivo palabras.txt", No se pudo terminar partida | Pruebas/Test8.mov, 00:04 -> 00:24 |
| 14 | `palabras.txt` vacío | Nueva Partida | "El archivo palabras.txt está vacío", se puede reintentar | | Pruebas/Test8.mov, 00:34 -> 00:53 |
| 15 | `historial.txt` en solo lectura (clic derecho → Propiedades → Solo lectura) | Terminar una partida | Mensaje "Error al guardar el historial", Victoria/Derrota sigue visible | Termina partida, pero deja constancia de error dentro del mismo mensaje | Pruebas/Test8.mov, video entero |
