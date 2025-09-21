# Lemmings (Java, consola) – `tp1`

Proyecto Java en `lemmingexamen/lemmings/src/tp1` que implementa un juego tipo **Lemmings** por consola, con arquitectura modular.

## Qué hay en el código (verificado)
- **Punto de entrada**: `Main.java` (paquete `tp1`).
- **Paquetes**: `tp1.control`, `tp1.logic`, `tp1.view`, `tp1.util`, `tp1.logic.gameobjects`, `tp1.logic.lemmingRoles`, `tp1.execptions`.
- **MVC ligero**:
  - `control`: *Controller*, *Command*, *CommandGenerator* y comandos (p. ej., `ExitCommand`, `HelpCommand`).
  - `logic`: motor del juego (`Game`, `Level`, entidades y roles de lemmings).
  - `view`: `ConsoleView` imprime estado y mensajes.
  - `util`: utilidades y mensajes (`Messages`, helpers).
- **Tests**: `Tests_V3.java` ejecuta escenarios de prueba desde consola.
- **Interfaz**: IO por consola estándar (mensajes de inicio/fin, errores y estado).

## Compilación y ejecución
Necesitas **JDK** (Java 17+ recomendable). Compila todo lo de `tp1` y ejecuta `tp1.Main`.

```bash
# En la raíz del repo:
cd lemmingexamen/lemmings/src/tp1

# Compilar a 'out'
mkdir -p out
javac -encoding UTF-8 -d out $(find . -name "*.java")

# Ejecutar el juego
java -cp out tp1.Main

# Ejecutar pruebas de consola (si aplica en tu flujo)
java -cp out tp1.Tests_V3
```

> Si usas Windows PowerShell, sustituye el `find` por:
> ```powershell
> javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
> java -cp out tp1.Main
> ```

## Diseño funcional (resumen)
- **Controller** coordina entrada del usuario, genera **comandos** con `CommandGenerator` y los aplica al **Game**.
- **Game/Level** gestionan el mapa, el avance por **ticks** y la lógica de victoria/derrota.
- **Lemmings y roles** en `tp1.logic.lemmingRoles` definen comportamientos.
- **ConsoleView** muestra el estado tras cada acción y mensajes de error desde `Messages`.

## Estructura (parcial)
```
tp1/
├─ Main.java
├─ Tests_V3.java
├─ control/            # Controller, Command, CommandGenerator, comandos...
├─ logic/              # Game, Level, entidades, roles
├─ view/               # ConsoleView
├─ util/               # Messages, utilidades
└─ execptions/         # Excepciones
```

## Notas
- El proyecto no depende de librerías externas según los imports vistos.
- La salida y la interacción son por consola.

