# La aventura de BERNI y SOFIDEB (Fabric 1.21.1)

## Obtener el .jar
Opción A, sin instalar nada (GitHub):
1. Crea un repositorio y sube TODO el contenido de esta carpeta, incluida `.github` (es una carpeta oculta).
2. Pestaña Actions > Compilar mod > Run workflow.
3. Al terminar, descarga el artefacto `bernimod`. Usa el jar que NO termina en `-sources`.

Opción B, en tu PC: instala JDK 21 y Gradle 8.10, y ejecuta `gradle build`. El jar queda en `build/libs/`.

## Instalar
Fabric Loader + Fabric API para 1.21.1. Copia el jar a la carpeta `mods`.
Dificultad distinta de Pacífico.

## Probar rápido (con trucos activados)
- `/berni saltar`    termina los 10 minutos
- `/berni aparecer`  hace aparecer un BERNI (solo así, no con /summon)
- `/berni mansion`   te lleva a la mansión

## Personalizar
- Tiempos, distancia y máximo de BERNIs: `Config.java`
- Frases: `Sofideb.java`
- Skins: `assets/bernimod/textures/entity/` (formato skin de jugador 64x64)
- Música propia: pon `musica.ogg` en `assets/bernimod/sounds/` y en `sounds.json` usa
  { "musica_sofideb": { "sounds": [ { "name": "bernimod:musica", "stream": true } ] } }
