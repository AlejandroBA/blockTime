# Bloques — Manual

*Gestor personal de tiempo por bloques. Versión 2 (web, archivo único).*

---

## 1. Qué es y por qué existe

Bloques no es un cronómetro ni una lista de tareas. Es un **motor de agendamiento con restricciones**: vos definís reglas a grueso (cuánto tiene que durar cada actividad y en qué franja del día puede caer), y el software arma un horario concreto que las cumple. Cada vez que generás un día sale distinto dentro de tus reglas.

La idea de fondo: dejar de decidir *en el momento* qué hacer y por cuánto tiempo, y dejar de mirar el reloj. Decidís las reglas una vez (de mañana, con energía), y después solo obedecés el bloque que toca. La decisión repetida —"¿sigo o paro?", "¿qué hago ahora?"— es donde el tiempo se diluye; el software la elimina. El reloj hace lo mismo: cuando sabés exactamente cuánto falta, empezás a negociar. Un bloque no es una cuenta regresiva; es un espacio donde algo ocurre.

Cuatro principios que guían todo el diseño:

- **El sistema decide los largos, no vos en el momento.** El mínimo de un bloque es un piso que te obliga a quedarte aunque quieras huir; el máximo es un techo que te saca aunque te estés clavando de más.
- **Azar acotado.** El día varía para que no sea una rutina rígida, pero siempre dentro de los bordes que pusiste.
- **Si no se puede, avisa.** Nunca inventa un horario que se pisa o que incumple tus mínimos.
- **El reloj es opcional.** La pantalla Correr arranca mostrando solo el nombre del bloque y su color, sin números. Podés encender la cuenta regresiva si la querés, pero la herramienta no te la impone.

---

## 2. Instalación

No requiere instalar nada ni tener internet (salvo la primera carga de las tipografías).

1. Guardá `bloques.html` donde quieras (escritorio, una carpeta, lo que sea).
2. Doble clic. Abre en tu navegador por defecto.

Lo que configures se guarda solo en el navegador (`localStorage`). Si abrís el archivo siempre desde el mismo navegador, tus franjas siguen ahí. Si cambiás de navegador o borrás datos de navegación, se pierden (la v1 no exporta todavía).

---

## 3. Conceptos clave

Conviene tener estos cuatro claros, porque son la base de todo:

**Franja (= actividad).** Una regla. No es un bloque concreto; es algo que *tiene que pasar* en algún lado dentro de una ventana de horario, sumando cierto tiempo. Ejemplo: "Trabajo: al menos 6 horas, en algún momento entre las 8:00 y las 18:00".

**Cupo.** El tiempo total que una franja tiene que sumar en el día. Puede ser fijo (6h exactas) o un rango (entre 5h y 7h). El cupo es el límite duro: aunque el rango de un bloque permita más, el bloque se corta por lo que quede de cupo.

**Bloque.** Una pieza concreta y ubicada en el tiempo (ej. "Trabajo, 9:00–11:00"). El software los genera a partir de las franjas. Una franja puede producir varios bloques.

**Ventana.** El rango de horario en el que una franja puede caer. Las ventanas **se pueden superponer** entre franjas distintas (trabajo 8–18, almuerzo 13–18, leer 8–24). El motor resuelve la superposición sin que los bloques se pisen.

### Tipos de franja

- **Se puede partir** (interrumpible): el cupo se reparte en varios bloques a lo largo del día. Ej: trabajo 6h → 2h + 2h + 2h, con otras cosas en el medio.
- **Bloque entero** (no se parte): una sola pieza que, una vez puesta, no se interrumpe ni se mueve. Ej: almuerzo de 1h, desayuno de 30 min.

### Rango del bloque: mínimo, máximo, variable

Solo aplica a franjas que **se pueden partir**. Define el tamaño de cada bloque individual:

- **Mínimo / máximo**: un bloque de trabajo va, por ejemplo, de 2:00 a 3:00.
- **Variable (±)**: cuánto azar se le mete al tamaño. Con variable 0:20, un bloque puede correrse 20 minutos arriba o abajo.
- **Interruptor "saltarse el mín/máx"**:
  - **Apagado** (cerrado): la variable mete azar *adentro* del rango. El bloque queda siempre entre 2:00 y 3:00.
  - **Encendido** (abierto): la variable puede *romper* el rango. Con mín 2:00, máx 3:00 y variable 0:20, el bloque real puede ir de **1:40 a 3:20**.

> El cupo manda sobre el rango. Si a Trabajo (cupo 6h) le quedan 2:40 sin repartir, el último bloque vale 2:40 aunque su máximo sea 3:00 — no hay de dónde sacar más tiempo.

---

## 4. Pestaña **Franjas**

Acá creás y editás tus franjas. Cada fila de la tabla es una franja; todos los campos se editan directamente en la celda, sin abrir ningún formulario aparte.

- **+ Nueva franja**: agrega una fila vacía al final de la tabla con valores por defecto. El cursor queda en el campo Nombre.
- **Cargar ejemplo**: llena la tabla con 5 franjas de prueba. *Ojo: reemplaza lo que tengas.*

### Columnas de la tabla

| Columna | Qué es |
|---|---|
| **Color** | Clic cicla por la paleta disponible. |
| **Nombre** | Cómo se llama la actividad. |
| **Desde / Hasta** | La ventana de horario (`H:MM`). |
| **Tipo** | **≋ partir** = se reparte en varios bloques. **▬ entero** = una sola pieza que no se interrumpe. Cambiar el tipo habilita o deshabilita las columnas siguientes. |
| **Total mín / máx** | El cupo del día. Si querés fijo, ponés el mismo valor en ambos. Para tipo *entero*, solo aplica Total mín (la duración exacta). |
| **Bloque mín / máx** | Rango de tamaño de cada bloque individual. Solo para tipo *partir*. |
| **Variable** | Azar de tamaño (`±`). `0:00` = sin azar. Solo para tipo *partir*. |
| **Último mín** | (Opcional) El último bloque del día puede bajar hasta este valor. Deja vacío para usar el mismo mínimo que el resto. |
| **Rango abierto** | Checkbox. Si está marcado, la variable puede romper el rango mín/máx. |
| **Consecutivos** | Checkbox. Si está marcado, el motor puede colocar dos bloques de esta actividad uno seguido del otro. |

Todos los tiempos en formato `H:MM` (ej. `2:00`, `0:30`). Los cambios se guardan automáticamente al salir de cada celda.

---

## 4b. Menú **Ajustes** (☰)

Botón en la esquina superior derecha del header. Al hacer click despliega un panel flotante; click en cualquier parte fuera lo cierra.

**Pantalla** — controla qué se muestra en la línea de tiempo y en el runner:

| Toggle | Default | Qué controla |
|---|---|---|
| Mostrar horario | apagado | Las horas de inicio y fin en la línea de tiempo. |
| Mostrar duración | encendido | La duración de cada bloque (timeline y runner). |
| Cuenta regresiva | apagado | Activa el modo preciso (reloj + barra fina) en el runner. Apagado muestra el modo ambiente (barra ancha + píldoras). |

**Al empezar** — comportamiento al presionar Empezar →:

- **Sincronizar con la hora actual**: el runner detecta qué bloque corresponde al momento actual y arranca desde ahí. Si la hora cae dentro de un bloque, arranca con el tiempo real restante (al segundo). Si el horario ya terminó, avisa y no hace nada. Persistido en `localStorage` bajo `bloques.sync`.

El estado de los tres toggles de pantalla se guarda en `localStorage` bajo `bloques.reloj`.

---

## 5. Pestaña **Día**

Acá el motor convierte tus franjas en un horario concreto.

- **Generar día**: arma un horario válido desde cero. Borra cualquier bloque fijado de la sesión anterior.
- **Otra versión**: genera otro horario válido distinto, respetando los bloques que hayas fijado.
- **Empezar →**: lleva ese horario a la pestaña Correr.

Los bloques se muestran en una línea de tiempo con su color y duración. Los huecos aparecen como **Libre**. Bloques cuya hora ya pasó aparecen desaturados; el bloque activo tiene un borde izquierdo blanco.

Si el motor no logra cumplir alguna regla (ej. pediste 8h de trabajo en una ventana de 6h), aparece un **aviso** arriba. No genera un horario roto.

### Fijar bloques

Haciendo click en cualquier bloque (no libre) de la línea de tiempo, ese bloque queda **fijo**: mantiene su posición y duración exactas en el siguiente "Otra versión". Los bloques fijos se marcan con un anillo blanco y la etiqueta *fijo*. Click de nuevo para desfijarlo.

- El tiempo que ocupa un bloque fijo se descuenta del cupo de su actividad antes de repartir el resto.
- Los bloques no fijos se reorganizan libremente alrededor de los fijos.
- **Generar día** siempre borra todos los pines.

---

## 6. Pestaña **Correr**

La vista en vivo mientras cumplís el día.

- En grande: el **nombre del bloque actual** en su color.
- Una **barra ancha** que se vacía de izquierda a derecha: llena = recién empezó, vacía = ya termina. Legible de lejos sin necesitar un número.
- Una **fila de píldoras** con los bloques que vienen, en orden y con su color.
- Debajo: el nombre del bloque **siguiente**.
- Cuando un bloque termina: **suena** un pitido, **parpadea** la pantalla y avanza solo al siguiente. (Si el navegador lo permite, también manda una notificación.)

Controles:

- **Pausar / Reanudar**: congela el progreso.
- **Listo, terminé**: cierra el bloque actual antes de tiempo y pasa al siguiente.

Al terminar el último bloque, muestra el cierre del día.

Los ajustes de pantalla y el modo ambiente/preciso se configuran en la pestaña **Ajustes**.

---

## 7. Cómo funciona el motor (para el curioso)

El problema es de **empaquetado con restricciones**, parecido a un *job scheduling*. El algoritmo de la v1 es una heurística de **empaquetado en secuencia por urgencia de ventana** (estilo *earliest-deadline-first*), elegida porque es feasible-by-construction: nunca produce un horario que se pisa.

Pasos:

1. **Construir piezas.** Cada franja "entera" produce una pieza. Cada franja "que se puede partir" se descompone con `splitIntoBlocks`: se elige un total dentro del cupo, y se reparte en *N* bloques, donde *N* se sortea al azar entre los valores que mantienen cada bloque dentro de su rango. (De acá sale la variedad: 6h puede salir 3h+3h o 2h+2h+2h.) El reparto se planea completo de una, para que no quede un pedazo huérfano más chico que el mínimo.

2. **Empaquetar en secuencia.** Se mantiene un cursor de tiempo. En cada paso se mira qué piezas pueden empezar ya (su ventana lo permite y terminan a tiempo) y se elige la más **urgente** (la que tiene menos margen antes de que su ventana la deje afuera), con un poco de azar entre las casi-igual de urgentes. Se coloca contiguo y el cursor avanza.

   Dos ajustes para generar más variedad:
   - **Cuello de botella:** si solo hay una pieza que cabe en el cursor actual, el motor puede saltar al próximo inicio de ventana (con 50% de probabilidad) en vez de colocarla de inmediato. El salto solo ocurre si la espera es ≤ 120 min, la pieza aún cabe tras el salto, y hay al menos otra actividad esperando. Esto evita que la actividad que "siempre entra primero" quede siempre al inicio.
   - **Tolerancia adaptativa:** al elegir entre los candidatos más urgentes, la tolerancia de holgura se amplía a 300 min cuando nadie está apretado (holgura mínima > 90 min), y se ajusta a 60 min cuando hay presión. Esto abre el azar en días holgados sin arriesgar nada en días ajustados.

3. **Marcar huecos.** Lo que queda sin ocupar se etiqueta como "Libre".

Por qué *no* se colocan los bloques en posiciones al azar: eso fragmenta las ventanas grandes y deja sin lugar a las actividades de cupo alto (en las pruebas, Trabajo casi nunca entraba). Empaquetar en secuencia imita cómo lo haría una persona a mano: las cosas grandes en bloques, las chicas en los bordes.

### Sobre las duraciones (de dónde salen los números de referencia)

La literatura de productividad apunta a que el foco sostenido dura **~50 a 90 minutos** antes de necesitar pausa (ritmo ultradiano; Huberman recomienda 1–2 bloques de 90 min con 10–30 de descanso). Datos más empíricos: el estudio de DeskTime 2025 vio ~75 min de foco / 33 de descanso en los más productivos; la versión clásica era 52/17. Pomodoro usa 25/5. Para trabajo profundo (programar) se critica que 25 min fragmenta, y se prefieren ventanas de 60–90.

> Casi todo esto es divulgación que cita la ciencia, no estudios clínicos duros. El rango sólido: bloques de foco de ~50–90 min, pausas de 10–20. Para vos, tirá más a 90/15 que a 25/5.

El software no impone estos números: vos ponés el mín/máx del bloque. Estos son la referencia para configurarlos.

---

## 8. Modelo de datos

Cada franja es un objeto. Tiempos en **minutos desde la medianoche** (8:00 = 480).

```js
{
  id: "trab",          // string único
  nombre: "Trabajo",
  color: "#6b7bd6",
  wStart: 480,         // ventana: inicio (min)
  wEnd: 1080,          // ventana: fin (min)
  entera: false,       // true = bloque entero, no se parte
  cupoMin: 360,        // total mínimo del día (min)
  cupoMax: 360,        // total máximo del día (min)
  // solo si entera === false:
  bmin: 120,           // bloque mínimo (min)
  bmax: 180,           // bloque máximo (min)
  bminLast: 30,        // mínimo del último bloque (min), opcional
  variable: 20,        // ± azar de tamaño (min)
  breach: false        // true = la variable puede romper bmin/bmax
}
```

Una franja entera usa `cupoMin === cupoMax === duración`, y no lleva `bmin/bmax/variable/breach`.

Se guardan en `localStorage` bajo la clave `bloques.acts` como un array JSON.

### Bloques fijos (pines)

El día generado (`diaActual`) lleva un array `pinned` con los bloques que el usuario fijó:

```js
{
  actId: "trab",       // id de la franja origen
  start: 540,          // inicio exacto (min)
  end: 660,            // fin exacto (min)
  nombre: "Trabajo",
  color: "#6b7bd6"
}
```

`pinned` vive solo en memoria de sesión; no se persiste en `localStorage`.

---

## 9. Limitaciones conocidas

1. **El recálculo "vivo" está a medias.** Cuando cortás un bloque con "Listo", avanza al siguiente pero **no re-reparte** el tiempo ahorrado entre los bloques que faltan. El recálculo real (volver a correr el motor desde la hora actual con los cupos restantes) está pendiente.
2. **No hay descansos automáticos.** Las pausas de 15–20 min que sugieren los estudios no se insertan solas; los huecos quedan como "Libre".
3. **No hay "recompensa en el camino".** La gamificación (rachas, foco real medido contra el rango, etc.) no está.
4. **No exporta ni sincroniza.** Los datos viven solo en el navegador local. No hay backup ni multi-dispositivo.
5. **El azar de *orden* es limitado.** Varía el tamaño y la cantidad de bloques, pero el orden tiende a repetirse cuando las ventanas son estrictas.
6. **No hay franjas por día de semana** (L/M/X/J/V/S/D), ni perfiles entre semana / fin de semana.
7. **No hay tareas concretas.** El sistema solo maneja categorías genéricas ("Trabajo"), no ítems específicos con nombre propio y prioridad.

---

## 10. Qué se hizo y qué falta

### Hecho

| Qué | Dónde se ve |
|---|---|
| Filosofía "dejar de mirar el reloj" como principio central | §1, diseño del runner |
| Tabla inline editable (sin formulario aparte) | Pestaña Franjas |
| Checkbox "Rango abierto" y "Consecutivos" directamente en cada fila | Pestaña Franjas |
| Menú Ajustes (☰) con toggles de pantalla y sync | Botón burger en el header |
| Defaults: horario y cuenta apagados por defecto | Ajustes → Pantalla |
| Runner modo ambiente: barra izquierda→derecha + píldoras de bloques siguientes | Pestaña Correr |
| Alarma con Web Worker (no se pierde en background) + timer con Date.now() | Pestaña Correr |
| Bloques pasados desaturados, bloque activo con borde indicador | Pestaña Día |
| Sincronización con hora actual (toggleable) | Ajustes → Al empezar |
| Bloques fijos: click para fijar posición, respetados en "Otra versión" | Pestaña Día |

### Pendiente (próximas iteraciones)

1. **Sistema de tareas.** Ítems concretos con nombre, duración min/max y prioridad numérica. Se integran al mismo motor que las franjas (modelo unificado): si no entran todas, se descartan por prioridad. Diseño bocetado, implementación pendiente.
2. **Recálculo vivo real.** Al presionar "Listo, terminé", redistribuir el tiempo restante con el motor desde la hora actual.
3. **Descansos automáticos configurables** entre bloques de foco.
4. **Exportar/importar** la configuración en JSON para backup.
5. **Gamificación mínima:** racha de días, foco real vs. planeado.
6. **Perfiles por día de semana** (entre semana / fin de semana).

---

## 11. Cómo extenderlo (dónde tocar el código)

Todo está en un solo archivo `bloques.html`, en bloques marcados con comentarios:

- **`MOTOR`** — `scheduleDay(activities, fixed=[])`, `splitIntoBlocks`, `pickTotal`. Funciones puras sin dependencia del DOM. `fixed` son los bloques fijados; el motor los respeta y ajusta cupos del resto.
- **`HELPERS`** — conversión de tiempos (`fmtHM`, `fmtDur`, `hmToMin`, `horaActualSeg`) y paleta.
- **`ESTADO`** — variables globales (`actividades`, `diaActual`, `syncActivo`) y `save()/load()`.
- **`CONFIG: tabla inline`** — `renderActs()`, `makeActRow(a)`, `saveField(id, field, val)`, `cambiarTipo(id, tipo)`, `cycleColor(id)`, `addNewAct()`. Sin formulario; cada campo guarda al perder el foco.
- **`DIA`** — `generar(fresh)`, `togglePin(b)`, `renderDia()`. `fresh=true` borra pines; `fresh=false` los conserva.
- **`CORRER`** — `empezarRun()`, `siguienteBloque(primero, restanteSeg)`, `tick()` (usa `Date.now()` + Web Worker `_worker`), `renderRun()` (modo ambiente o preciso), `updateClock()`, `togglePause()`.
- **`EJEMPLO`** — las 5 franjas de prueba.
- **`TOGGLES DE RELOJ`** — `reloj` objeto de estado, `applyReloj()`, `applyAjustesUI()`.
- **`WIRING`** — conexión de botones y los tres checkboxes de Ajustes.

**Para el recálculo vivo** (pendiente #2): el punto de entrada es `listoAntes()`. Habría que reconstruir las franjas restantes con cupos reducidos y `wStart = max(ventana original, ahora)`, llamar `scheduleDay` de nuevo, y reemplazar `run.cola`.

**Para el sistema de tareas** (pendiente #1): agregar `prioridad` al modelo de franja. En `scheduleDay`, cuando no entran todas las piezas, descartar por prioridad ascendente en vez de reportar todo como faltante. La UI agrega un formulario de tarea simplificado (nombre, durMin, durMax, prioridad, franja opcional).
