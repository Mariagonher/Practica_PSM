\# Casos de prueba v1.1



\## Historia #6: modo de dos jugadores con roles alternos



| Caso | Accion | Resultado esperado | Resultado obtenido |

|---|---|---|---|

| 1 | Elegir modo 1 | Funciona la partida contra el sistema, como en v1.0 | Correcto. Se jugó una partida completa hasta la victoria |

| 2 | Elegir modo 2, partida 1 | El Jugador 1 propone la palabra y el Jugador 2 adivina | Correcto |

| 3 | Terminar la partida 1 | En la partida 2 se invierten los roles | Correcto. En la partida 2 propone el Jugador 2 y adivina el Jugador 1 |

| 4 | Tras escribir la palabra secreta | La pantalla se despeja y no se ve la palabra | Parcial. La pantalla se despeja con 40 líneas en blanco, pero la palabra queda tecleada más arriba en el historial de la consola |

| 5 | Proponer una palabra con números o de 1 letra | Se rechaza y se vuelve a pedir | Correcto |

| 6 | Jugar 5 partidas seguidas | Se juegan las 5 y el programa termina | Correcto. Se jugaron las 5 partidas y el programa terminó |

Observación: en la partida 1 del modo 2, repetir la letra "e" sumó un fallo más.





\## Historia #7: marcador y ganador de la competición



Regla aplicada: gana la competición quien llegue primero a 3 victorias (mejor de cinco). Gana el punto de cada partida el adivinador si acierta la palabra, y el proponente si el adivinador agota los intentos. Por esto, la competición puede terminar antes de la partida 5 (esto modifica el caso 6 de la historia #6).



| Caso | Accion | Resultado esperado | Resultado obtenido |

|---|---|---|---|

| 7 | El adivinador acierta la palabra | Punto para el adivinador y se muestra el marcador | Correcto. Con "maria" el marcador pasó a 0-1 y con "loli" a 1-1 |

| 8 | El adivinador falla 6 veces | Punto para el proponente y se muestra la palabra | Correcto. Con "alma", "pepi" y "kiwi" se mostró la palabra y el punto fue para el proponente |

| 9 | Terminar cualquier partida | Se muestra el marcador actualizado | Correcto. Se mostró tras cada partida |

| 10 | Un jugador llega a 3 victorias | La competición termina y se anuncia el ganador | Correcto. Con 1-3 terminó en la partida 4 y anunció "Jugador 2 gana la competición" |

| 11 | Marcador de 2-2 | Se juega la partida 5 y decide el ganador | Correcto. Tras 2-2 en la partida 4 se jugó la partida 5 con "domino" y ganó el Jugador 2 (marcador final 2-3) |

| 12 | Elegir modo 1 (regresión) | La partida contra el sistema funciona como antes | Correcto. Una partida con victoria y otra con derrota, y rechazó entradas de más de una letra |











\## Historia #8: la repetición de una letra no consume intento



Regla aplicada: si el jugador introduce una letra que ya había introducido (acertada o fallada, en mayúscula o minúscula), se le avisa y no se suma ningún fallo.



| Caso | Acción | Resultado esperado | Resultado obtenido |

|---|---|---|---|

| 13 | Repetir una letra acertada | Aviso de letra repetida, sin cambios en los fallos | Correcto. En modo 1 (teclado), al repetir a tras acertarla avisó y mantuvo Fallos: 1/6  |

| 14 | Repetir una letra fallada | Aviso de letra repetida y los fallos no aumentan | Correcto. En modo 2, partida 1 (zapato), al repetir f tras fallar avisó y mantuvo Fallos: 1/6 |

| 15 | Repetir una letra cambiando mayúscula/minúscula (a y A) | Se considera repetida | Correcto. En modo 2, partida 1 (amor), tras a introducir A avisó como repetida y mantuvo Fallos: 0/6 |

| 16 | Introducir una letra nueva después de una repetida | Funciona con normalidad | Correcto. En modo 1 (teclado), tras repetir a, introducir d acertó y actualizó |

| 17 | Repetir una letra en el modo 2 (competición) | Mismo comportamiento que en el modo 1 | Correcto. En modo 2 se repitieron letras acertadas (a), en mayúscula (A) y falladas (f, n) sin sumar fallos. |











\## Historia #9: regresión de las funcionalidades de v1.0



Se ejecutan en el modo 1 (contra el sistema) los casos que cubren las historias #2 a #5 de v1.0. Cambio intencionado ya conocido, que no se cuenta como regresión: repetir una letra ya no consume intento (historia #8).



| Caso | Historia de v1.0 | Acción | Resultado esperado | Resultado obtenido |

|---|---|---|---|---|

| R1 | #2 | Arrancar una partida | Se muestra un guion por cada letra de la palabra | Correcto. Los guiones coincidieron con las letras de "metodo" (6), "ordenador" (9) y "clase" (5) |

| R2 | #2 | Arrancar el programa varias veces | La palabra se elige del catálogo y cambia entre partidas | Correcto. En 4 ejecuciones salieron "metodo", "ordenador", "clase" y "metodo" (repetida por azar) |

| R3 | #3 | Introducir una letra que está en la palabra | Aparece en todas sus posiciones | Aparece en todas sus posiciones | Correcto. La "o" apareció en las dos posiciones de "metodo" y de "ordenador" |

| R4 | #3 | Introducir una letra en mayúscula | Se trata igual que la minúscula | Introducir una letra en mayúscula | Se trata igual que la minúscula | Correcto. "A" se trató como la "a" ya usada y "M" como una "m" fallada |

| R5 | #3 | Introducir varias letras, un número o nada | Se rechaza con aviso y no suma fallo | Se rechaza con aviso y no suma fallo | Correcto. "av", "as", "5" y la línea vacía dieron "Escribe una sola letra" sin sumar fallos |

| R6 | #4 | Introducir una letra que no está | Suma un fallo y el dibujo avanza | Correcto. Cada letra fallada sumó un fallo y el dibujo avanzó |

| R7 | #4 | Llegar a 6 fallos | El dibujo se completa y la partida termina | Correcto. Con "clase" se llegó a 6/6, el dibujo se completó y la partida terminó |

| R8 | #5 | Adivinar la palabra completa | Mensaje de victoria | Correcto. Victoria con "metodo", "ordenador" y "metodo" |

| R9 | #5 | Agotar los 6 intentos | Mensaje de derrota y se muestra la palabra | Correcto. Con "clase" salió el mensaje de derrota y "La palabra era: clase" |

