# FuryAntiElytra

**FuryAntiElytra** es un plugin base y moderno para Minecraft Paper (y derivados como Purpur) diseñado para restringir y desactivar el vuelo con Elytras en mundos específicos. 

Está construido utilizando las APIs modernas de PaperMC, compilando bajo **Java 25** y soportando el sistema de registro de comandos basado en Brigadier.

---

## Características

- **Desactivación de Elytras por Mundo**: Cancela el uso de Elytras en tiempo real en los mundos configurados.
- **Soporte de Colores Avanzado (Adventure/MiniMessage)**: La configuración de mensajes permite tanto códigos de color tradicionales (ej. `&c`) como tags modernos de MiniMessage (ej. `<red>Mensaje</red>`).
- **Control de Spam**: Envía avisos a los jugadores con un cooldown de 2 segundos para no saturar el chat.
- **Permiso de Bypass**: Permite otorgar excepciones a ciertos jugadores para que puedan volar libremente incluso en mundos restringidos.
- **Registro de Comandos Moderno**: Utiliza el nuevo sistema de Paper `LifecycleEventManager` y `BasicCommand` para registrar comandos dinámicamente y con soporte nativo de autocompletado.

---

## Requisitos

- **Servidor**: PaperMC, Purpur u otro fork compatible con versión **26.1.2** o superior.
- **Java**: Versión **25** (Eclipse Temurin recomendado).

---

## Instalación y Compilación

1. Clona o descarga el repositorio del proyecto.
2. Abre la consola en la raíz del proyecto.
3. Compila el código ejecutando el siguiente comando:
   ```bash
   ./gradlew build
   ```
4. El archivo JAR compilado se generará en la ruta:
   `app/build/libs/FuryAntiElytra.jar`
5. Copia el archivo `FuryAntiElytra.jar` dentro de la carpeta `plugins/` de tu servidor y reinícialo.

---

## Configuración (`config.yml`)

El archivo de configuración se crea automáticamente en `plugins/FuryAntiElytra/config.yml` al iniciar el servidor por primera vez:

```yaml
# FuryAntiElytra Configuration

# Interruptor global para activar/desactivar el plugin
enabled: true

# Define si se debe respetar el permiso de bypass (furyantielytra.bypass)
use-bypass-permission: true

# Mensaje que se le envía al jugador cuando se cancela su vuelo.
# Admite tanto códigos tradicionales (ej. &c) como tags MiniMessage (ej. <red>Text</red>).
# Si se deja vacío, no se enviará ningún mensaje.
deny-message: "&c[FuryAntiElytra] The use of Elytra is disabled in this world!"

# Lista de mundos (distingue mayúsculas/minúsculas) donde está prohibido el vuelo con Elytras.
blocked-worlds:
  - world
```

---

## Comandos y Permisos

### Comandos
- `/furyantielytra reload` (Alias: `/fae reload`, `/antielytra reload`) - Recarga la configuración del plugin desde el disco.
- `/furyantielytra status` (Alias: `/fae status`, `/antielytra status`) - Muestra el estado del plugin y los mundos bloqueados.

### Permisos
- `furyantielytra.admin`: Permite usar el comando `/furyantielytra` (`reload` y `status`). *Por defecto: OP*.
- `furyantielytra.bypass`: Permite volar con Elytra en los mundos bloqueados si `use-bypass-permission` está activo. *Por defecto: Nadie*.
