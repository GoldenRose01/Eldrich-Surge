# Workflow di sviluppo (Minecraft 26.4, Fabric)

Schema ricavato con Graphify (indice di `Eldrich-Surge` e `enchlib`, commit `e8d1c06`) e dal build verificato su 26.4.

## Mappa dei moduli

```mermaid
flowchart LR
    subgraph ES[Eldrich-Surge - mod Fabric, Java + Kotlin]
        DEF[ModEnchantmentDefinitions<br/>124 incantesimi] --> CAPS[EnchantmentCapsConfig<br/>tetti, rarita, tavoli]
        DEF --> MECH[enchantment.mechanics<br/>danni, loot, fusioni]
        CAPS --> MENU[AdvancedEnchantmentMenu<br/>FusionAltarMenu]
        MENU --> SCR[client: AdvancedEnchantmentScreen<br/>FusionAltarScreen, EldritchScreens]
        MECH --> LOOT[loot_table/bloody_mary<br/>una testa per mob]
        DEF --> BRIDGE[EnchLibIntegration<br/>solo reflection]
    end
    subgraph EL[enchlib - libreria opzionale]
        API[EnchantLibAPI] --> WORLD[config per mondo<br/>/plusec, /gameset]
        PEM[ProgressiveEnchantmentMenu + Screen]
    end
    BRIDGE -. isModLoaded guard .-> API
```

Eldrich-Surge non dipende da enchlib a compile-time. Il ponte e `EnchLibIntegration.synchronizeEnchantments()`, che chiama `EnchantLibAPI` via reflection solo se la mod e caricata. Le chiamate mancanti (API vecchia) degradano con un warning.

## Ciclo di lavoro

```mermaid
flowchart TD
    A[Controlla versioni: manifest Mojang,<br/>Fabric Loader, Loom, Fabric API, Fabric Kotlin] --> B[Aggiorna gradle.properties<br/>e wrapper Gradle]
    B --> C[Build enchlib -> jar/enchlib-mc26.4-VERSIONE.jar]
    C --> D[Build Eldrich-Surge<br/>enchlib_version punta a quel jar]
    D --> E{Errori di compilazione?}
    E -- si --> F[Correggi API cambiata in 26.4<br/>vedi tabella sotto]
    F --> D
    E -- no --> G[check: 13 programmi verify*<br/>codec, loot, scaling, ricette]
    G --> H{Fallisce?}
    H -- si --> I[Dati nuovi di 26.4, es. un mob senza testa]
    I --> G
    H -- no --> J[Smoke test runClient/runServer<br/>con enchlib in External_mod]
    J --> K[Release: Jar/eldrich-surge-26.4+-VERSIONE.jar]
```

Comandi (richiedono **Java 25** e Gradle 9.9+):

```
cd enchlib && ./gradlew build -x test          # produce jar/enchlib-mc26.4-<ver>.jar
cd ../Eldrich-Surge && ./gradlew build         # compila, esegue verify*, produce Jar/eldrich-surge-26.4+-<ver>.jar
./gradlew runClient                             # carica anche ../enchlib/jar/enchlib-mc26.4-<enchlib_version>.jar
```

## Cosa cambia in 26.4 (gia applicato)

| Area | Prima (26.3) | 26.4 |
|---|---|---|
| Costruttore `Slot` | 4 argomenti | serve `Slot.Section` (INPUT, SECOND_INPUT, INVENTORY, HOTBAR) |
| `extractContents` | `(graphics, mouseX, mouseY, partialTick)` | `(graphics)`, mouse da `graphics.mouseX()/mouseY()` |
| Pipeline GUI | `RenderPipelines.GUI_TEXTURED` | `GuiPipeline.TEXTURED` |
| `MenuScreens.register` | `(menuType, ctor)` | primo argomento `BuiltInClientRegistries.MENU_SCREEN` |
| Visibilita bottoni | campo `visible` | `setVisible()/isVisible()` |
| Slot sotto il mouse | campo `hoveredSlot` | `getHoveredSlot().slot()` |
| Nuovo mob | - | `minecraft:frostbite`: tabella in `bloody_mary/entities`, tag `undead` e `geographical/cold` (assegnazione EnchLib) |

Prima queste modifiche erano filtri di testo nel `build.gradle.kts`; ora sono nel codice sorgente.

## Regole del repo da ricordare

- La versione si incrementa solo se si chiede esplicitamente un JAR (`AGENTS.md`).
- Ad ogni release controllare l'ultimo snapshot 26.4 sul manifest Mojang e il Fabric API compatibile.
- Il ramo `horizon-26.3` (copia per launcher solo Rust) non si tocca; si adatta solo su richiesta.
