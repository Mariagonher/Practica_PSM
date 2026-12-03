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

**Indicadores:** error de estimación por incremento; distribución del esfuerzo por fase; evolución del error entre v1.0 y v1.1.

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
- Esfuerzo de corrección = suma de minutos de corrección / esfuerzo real × 100.

**Indicadores:** defectos por fase de introducción y de detección en cada incremento; defectos por KLOC; porcentaje del esfuerzo dedicado a corrección; número de defectos de regresión.

**Fuente:** Process Dashboard (registro de defectos) y GitHub Issues para la regresión.

**Periodicidad:** cada defecto se registra en el momento en que se detecta y corrige; análisis al cerrar cada incremento (postmortem).

**Criterios de interpretación:** un porcentaje alto de defectos detectados tarde (en pruebas) indica que las revisiones previas son insuficientes. Los defectos por KLOC dependen del tamaño y no son una medida de calidad global del producto. Solo se compararán con las estadísticas grupales teniendo en cuenta las diferencias de alcance. No se mide el tiempo de resolución de defectos (medida condicionada), por no registrarse marcas de tiempo de detección y corrección.

**Decisiones que apoya:** reforzar la revisión previa a la compilación y a las pruebas en el incremento 2, y elegir la hipótesis de mejora.
### NI-3. Tamaño y complejidad estructural

*(pendiente)*

### NI-4. Progreso y entrega

*(pendiente)*

## 3. Definiciones de conteo

Se aplica el mismo criterio en v1.0 y v1.1, con la misma herramienta o script:

- **LOC:** líneas físicas de los ficheros `.java` de `src/main`. No se cuentan líneas en blanco, comentarios ni ficheros de prueba.
- **Clases:** clases declaradas, incluidas las internas y los enums.
- **Métodos:** métodos y constructores declarados.
- **Esfuerzo:** minutos efectivos de trabajo registrados en Process Dashboard.
- **Duración:** tiempo de calendario, calculado a partir de marcas de tiempo, nunca a partir de los minutos de esfuerzo.

## 4. Uso de Process Dashboard

*(pendiente)*

## 5. Uso de GitHub

*(pendiente)*

## 6. Calidad de datos

*(pendiente)*

## 7. Limitaciones

*(pendiente)*