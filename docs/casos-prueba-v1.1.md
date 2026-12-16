\# Casos de prueba v1.1



\## Historia #6: modo de dos jugadores con roles alternos



| Caso | Acción | Resultado esperado | Resultado obtenido |

|---|---|---|---|

| 1 | Elegir modo 1 | Funciona la partida contra el sistema, como en v1.0 | Correcto. Se jugó una partida completa hasta la victoria |

| 2 | Elegir modo 2, partida 1 | El Jugador 1 propone la palabra y el Jugador 2 adivina | Correcto |

| 3 | Terminar la partida 1 | En la partida 2 se invierten los roles | Correcto. En la partida 2 propone el Jugador 2 y adivina el Jugador 1 |

| 4 | Tras escribir la palabra secreta | La pantalla se despeja y no se ve la palabra | Parcial. La pantalla se despeja con 40 líneas en blanco, pero la palabra queda tecleada más arriba en el historial de la consola |

| 5 | Proponer una palabra con números o de 1 letra | Se rechaza y se vuelve a pedir | Correcto |

| 6 | Jugar 5 partidas seguidas | Se juegan las 5 y el programa termina | Correcto. Se jugaron las 5 partidas y el programa terminó |

Observación: en la partida 1 del modo 2, repetir la letra "e" sumó un fallo más.

