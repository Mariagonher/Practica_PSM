# Plan de medición PSM

## 1. Introducción y alcance

Este plan define cómo se medirá el desarrollo individual de un juego del ahorcado en Java (aplicación de consola) en dos incrementos: v1.0 (versión básica) y v1.1 (modo de competición entre dos jugadores). Se aplica el enfoque PSM, con registro personal de tiempos y defectos en Process Dashboard (plantilla PSP1) y trazabilidad del código y de las unidades de trabajo en GitHub.

## 2. Necesidades de información

### NI-1. Esfuerzo y precisión de estimación

**Necesidad de información:** conocer el esfuerzo que requiere cada incremento y la precisión con la que lo estimo.

**Preguntas**
- ¿Cuánto esfuerzo estimé y cuánto invertí realmente en cada incremento?
- ¿Cómo se reparte el esfuerzo entre las fases?
- ¿Mejora mi estimación de v1.0 a v1.1?

**Atributos:** esfuerzo (minutos efectivos de trabajo, distinto de la duración de calendario) y precisión de la estimación.

**Medidas base**
- Esfuerzo estimado por incremento (min).
- Esfuerzo real por incremento (min).
- Minutos por fase: planificación, diseño, codificación, compilación, pruebas y postmortem.
- Tamaño estimado y real (LOC), según el criterio del apartado 3.

**Medidas derivadas**
- Error porcentual firmado = (real − estimado) / estimado × 100.
- Error absoluto = |real − estimado|.
- Porcentaje de tiempo por fase = minutos de la fase / esfuerzo real × 100.
- Productividad física = LOC / hora de esfuerzo (solo descriptiva).
- Total Time planificado frente a real = esfuerzo planificado (min) y esfuerzo real (min) por incremento.
- CPI (índice coste-rendimiento) = tiempo planificado / tiempo real; un valor menor que 1 indica que el trabajo costó más de lo previsto.
- Comparación entre v1.0 y v1.1 del esfuerzo, la estimación y los defectos.

**Indicadores:** error de estimación por incremento; Total Time planificado frente a real y CPI; distribución del esfuerzo por fase; LOC/hora; esfuerzo de corrección (Failure COQ, ver NI-2); evolución del error entre v1.0 y v1.1.

**Fuente:** Process Dashboard (plantilla PSP1).

**Periodicidad:** registro continuo mientras trabajo; análisis al cerrar cada incremento (postmortem).

**Criterios de interpretación:** error positivo = subestimación; error negativo = sobrestimación. LOC/hora no se usa para inferir productividad global ni calidad del producto. Los resultados se comparan entre mis dos incrementos y con las estadísticas grupales, sin valorarlos como "mejores" o "peores" por sí solos.

**Decisiones que apoya:** ajustar la estimación del incremento 2 y formular la hipótesis de mejora.
### NI-2. Defectos y calidad

**Necesidad de información:** conocer cuántos defectos introduzco, en qué fases, cuándo los detecto y cuánto esfuerzo cuesta corregirlos.

**Preguntas**
- ¿Cuántos defectos introduzco en cada fase y cuántos elimino en cada fase?
- ¿Cuánto esfuerzo dedico a corregirlos?
- ¿Aparecen defectos de regresión en v1.1 en funciones que ya funcionaban en v1.0?

**Atributos:** inyección de defectos, eliminación de defectos y esfuerzo de corrección.

**Medidas base**
- Número de defectos por fase de introducción (Process Dashboard).
- Número de defectos por fase de detección/eliminación (Process Dashboard).
- Minutos dedicados a corregir cada defecto (Process Dashboard).
- Número de incidencias de regresión en v1.1 (registro de defectos y issue de verificación).

**Medidas derivadas**
- Defectos por KLOC = defectos / LOC × 1000 (LOC según el apartado 3).
- Porcentaje de defectos detectados antes de pruebas = defectos detectados en diseño, codificación y compilación / total × 100.
- Esfuerzo de corrección (Failure COQ, coste de la calidad por fallos) = suma de minutos de corrección / esfuerzo real × 100. Es el porcentaje del tiempo dedicado a corregir defectos, calculado por Process Dashboard en su análisis de datos PSP.

**Indicadores:** defectos por fase de introducción y de detección en cada incremento; defectos por KLOC; porcentaje del esfuerzo dedicado a corrección; número de defectos de regresión.

**Fuente:** Process Dashboard (registro de defectos) y GitHub Issues para la regresión.

**Periodicidad:** cada defecto se registra en el momento en que se detecta y corrige; análisis al cerrar cada incremento (postmortem).

**Criterios de interpretación:** un porcentaje alto de defectos detectados tarde (en pruebas) indica que las revisiones previas son insuficientes. Los defectos por KLOC dependen del tamaño y no son una medida de calidad global del producto. Solo se compararán con las estadísticas grupales teniendo en cuenta las diferencias de alcance. No se mide el tiempo de resolución de defectos (medida condicionada), por no registrarse marcas de tiempo de detección y corrección.

**Decisiones que apoya:** reforzar la revisión previa a la compilación y a las pruebas en el incremento 2, y elegir la hipótesis de mejora.
### NI-3. Tamaño y complejidad estructural

**Necesidad de información:** conocer cómo crece el producto entre v1.0 y v1.1 y cuál es su estructura, con un criterio de conteo constante.

**Preguntas**
- ¿Cuántas líneas de código, clases y métodos tiene cada versión?
- ¿Cuánto código se incorpora o modifica en el incremento 2?
- ¿Cómo evoluciona la estructura (tamaño medio de clases y métodos)?

**Atributos:** tamaño físico del código y tamaño estructural.

**Medidas base**
- LOC por versión (v1.0 y v1.1), según el criterio del apartado 3.
- Número de clases por versión.
- Número de métodos por versión.
- LOC incorporadas o modificadas en el incremento (Process Dashboard).

**Medidas derivadas**
- Crecimiento de LOC = LOC v1.1 − LOC v1.0, y en porcentaje sobre v1.0.
- Métodos por clase = métodos / clases.
- LOC por método = LOC / métodos.

**Indicadores:** evolución de LOC, clases y métodos entre versiones; métodos por clase; LOC por método.

**Fuente:** código del repositorio en las etiquetas v1.0 y v1.1 (script de conteo único) y Process Dashboard.

**Periodicidad:** una medición al publicar cada release, con el mismo método y herramienta.

**Criterios de interpretación:** LOC, clases y métodos son aproximaciones parciales al tamaño. No se equipara el número de líneas modificadas que muestra Git con el tamaño final del producto. La complejidad ciclomática (WMC) no se mide en esta práctica.

**Decisiones que apoya:** valorar si el crecimiento de v1.1 es coherente con el alcance añadido y ajustar la estimación de tamaño de una posible tercera iteración.
### NI-4. Progreso y entrega

**Necesidad de información:** conocer si cumplo lo que me comprometo a entregar en cada incremento, cuánto tardan las unidades de trabajo en completarse y cómo se publican las versiones.

**Preguntas**
- ¿Qué proporción de las unidades de trabajo comprometidas he completado en cada incremento?
- ¿Cuánto tiempo de calendario transcurre desde que empiezo una unidad hasta que la cierro?
- ¿Cuándo y con qué commit se publica cada release, y cuánto tarda desde el último cambio relevante?

**Atributos:** progreso respecto al plan, duración de las unidades de trabajo y entrega de versiones.

**Medidas base**
- Unidades de trabajo comprometidas por incremento (issues asignadas a cada iteración).
- Unidades de trabajo completadas por incremento (issues cerradas).
- Marca temporal de inicio de cada unidad (paso a *In progress*) y de finalización (cierre de la issue), obtenidas de GitHub.
- URL, etiqueta, commit y fecha de publicación de v1.0 y v1.1.
- Fecha del último commit relevante de cada incremento.

**Medidas derivadas**
- Cumplimiento del compromiso = unidades completadas / unidades comprometidas × 100.
- Cycle time de una unidad = fecha de cierre − fecha de inicio (tiempo de calendario).
- Frecuencia de publicación = número de releases por período.
- Tiempo commit→release = fecha de publicación de la release − fecha del último commit relevante.

**Indicadores:** cumplimiento del compromiso por incremento; cycle time medio y por unidad; fechas y tiempo commit→release de v1.0 y v1.1.

**Fuente:** GitHub (issues, project, commits y releases) y el plan de iteraciones.

**Periodicidad:** las marcas de tiempo se registran en el momento en que ocurre cada evento; el cálculo se hace al cerrar cada incremento.

**Criterios de interpretación:** los intervalos se calculan a partir de marcas de tiempo, no de los minutos de esfuerzo. Si falta alguna marca, el valor se indica como no disponible y no se sustituye por cero ni se reconstruye. Una GitHub Release no es un despliegue en producción, por lo que las medidas de entrega no equivalen a las métricas DORA. No se infiere productividad ni calidad a partir del número de commits.

**Decisiones que apoya:** ajustar el número de unidades comprometidas en una posible tercera iteración y evaluar si el flujo de trabajo es regular.
## 3. Definiciones de conteo

Se aplica el mismo criterio en v1.0 y v1.1, con la misma herramienta o script:

- **LOC:** líneas físicas de los ficheros `.java` de `src/main`. No se cuentan líneas en blanco, comentarios ni ficheros de prueba.
- **Método de conteo de LOC:** se utiliza el contador de archivos y directorios de Process Dashboard (Archivo, Contar archivo/directorio) sobre el directorio de código fuente, con la misma configuración en v1.0 y v1.1. El total se anota en el Project Plan Summary (Total Size). Si se emplea un script propio, se aplica el mismo criterio en ambas versiones.
- **Clases:** clases declaradas, incluidas las internas y los enums.
- **Métodos:** métodos y constructores declarados.
- **Esfuerzo:** minutos efectivos de trabajo registrados en Process Dashboard.
- **Duración:** tiempo de calendario, calculado a partir de marcas de tiempo, nunca a partir de los minutos de esfuerzo.

## 4. Uso de Process Dashboard

- Se utilizará la plantilla **PSP1** de Process Dashboard, una por incremento (v1.0 y v1.1).
- Se crea un proyecto independiente en la jerarquía de Process Dashboard para cada incremento (v1.0 y v1.1). Dentro de cada uno, el tiempo y los defectos se registran por unidad de trabajo (historia de usuario) al pasar por las fases de diseño, codificación, compilación y pruebas.
- Fases registradas: planificación, diseño, codificación, compilación, pruebas y postmortem.
- **Tiempos:** se activa el cronómetro al empezar a trabajar y se pausa en cada interrupción, de modo que solo se registren minutos efectivos de trabajo.
- **Defectos:** se registra cada defecto en el momento en que se detecta, indicando la fase de introducción, la fase de detección y los minutos de corrección.
- **Estimación:** en la fase de planificación se estima el tamaño (LOC) y el esfuerzo del incremento. En el postmortem se anotan los valores reales.
- **Respaldo:** al cerrar cada incremento se exportan los datos y se guardan en el repositorio, sin modificarlos después.

## 5. Uso de GitHub

- **Repositorio:** un repositorio individual con commits pequeños y descriptivos, repartidos a lo largo del trabajo. No se reescribe el historial ni las etiquetas después de cada entrega.
- **Milestones:** E1 Entrega plan medicion (6 dic), E2 Entrega version 1.0 (15 dic), E3 Entrega version 1.1 y mediciones (20 dic) y E4 Entrega informe individual (11 ene).
- **Project:** tablero con las columnas Backlog, Ready, In progress, In review y Done, y dos iteraciones: Iteration 1 (7-15 dic, v1.0) e Iteration 2 (16-20 dic, v1.1).
- **Issues:** cada unidad de trabajo es una issue, clasificada como Feature, Task o Bug y asignada a su milestone. Las unidades comprometidas de cada incremento son las issues asignadas a su iteración.
- **Flujo de cada unidad:** se mueve a *In progress* solo cuando empiezo a trabajar en ella y se crea su rama desde la issue. Al terminar se abre un Pull Request con `Closes #n` y se fusiona, lo que cierra la issue y la pasa a *Done*.
- **Marcas temporales:** el inicio de una unidad es su paso a *In progress* y el fin es el cierre de la issue. Las tarjetas se mueven en el momento real, nunca en bloque ni con posterioridad.
- **Releases:** v1.0 y v1.1 se publican con etiqueta, commit identificable, descripción de las funcionalidades e instrucciones de compilación y ejecución.

## 6. Calidad de datos

- Esfuerzo (minutos efectivos) y duración (tiempo de calendario) se registran y se analizan por separado.
- Un valor no disponible no equivale a cero: si falta una marca temporal o una medida no es aplicable, se indica como no disponible según las convenciones de la plantilla oficial.
- No se inventan ni se reconstruyen datos sin evidencia.
- Los criterios de conteo (LOC, clases y métodos) son los mismos en v1.0 y v1.1.
- Se conserva la trazabilidad entre Process Dashboard, el repositorio y el archivo estructurado de medidas de E3.

## 7. Limitaciones

- LOC, clases y métodos son aproximaciones parciales al tamaño. No se infiere productividad global ni calidad a partir de LOC/hora, defectos por KLOC o número de commits.
- No se mide la complejidad ciclomática (WMC), por ser opcional y requerir un analizador estático.
- No se mide el tiempo de resolución de defectos, por no registrarse marcas de tiempo de detección y corrección.
- No se utiliza integración continua, por lo que no hay resultados de CI.
- Una GitHub Release no es un despliegue en producción, así que las medidas de entrega no equivalen a las métricas DORA.
- Al ser un proyecto individual y pequeño, los datos de dos incrementos no permiten generalizar y la comparación con el grupo debe considerar las diferencias de alcance y de medición.
- La plantilla oficial de datos se publicará antes de E3, por lo que este plan no fija nombres de campos.