# Buscaminas POO

Proyecto final de **Programación Orientada a Objetos** desarrollado en Java.  
El sistema consiste en una versión en consola del juego **Buscaminas**, aplicando conceptos de POO, patrón MVC, manejo de excepciones, persistencia de datos, pruebas unitarias y control de versiones con GitHub.

---

## Repositorio

```text
https://github.com/itsneicer69/POOEXAMEN.git
```

---

## Descripción del proyecto

Este proyecto implementa el juego **Buscaminas en consola** con un tablero de **10x10 casillas** y **10 minas** generadas de forma aleatoria.

El objetivo del jugador es descubrir todas las casillas seguras sin seleccionar una mina.  
Si el jugador revela una mina, pierde la partida.  
Si descubre todas las casillas que no contienen minas, gana.

El juego permite revelar casillas, marcar posibles minas, guardar una partida y cargar una partida guardada.

---

## Funcionalidades

- Tablero de 10x10.
- Generación aleatoria de 10 minas.
- Coordenadas en formato `A1`, `A5`, `B10`, `J3`.
- Revelado de casillas.
- Marcado y desmarcado de posibles minas.
- Cálculo de minas adyacentes.
- Revelado automático de casillas vacías.
- Validación de victoria.
- Validación de derrota.
- Guardado de partida en archivo binario.
- Carga de partida guardada.
- Manejo de excepciones personalizadas.
- Aplicación del patrón Modelo-Vista-Controlador.
- Pruebas unitarias con JUnit.

---

## Comandos del juego

| Comando | Descripción |
|---|---|
| `R A5` | Revela la casilla A5. |
| `M B10` | Marca o desmarca la casilla B10 como posible mina. |
| `G` | Guarda la partida actual. |
| `S` | Regresa al menú principal. |

---

## Símbolos del tablero

| Símbolo | Significado |
|---|---|
| `#` | Casilla cubierta. |
| `M` | Casilla marcada como posible mina. |
| `X` | Mina. |
| `V` | Casilla vacía sin minas alrededor. |
| `1-8` | Cantidad de minas cercanas. |

---

## Estructura del proyecto

```text
POO/
├── src/
│   ├── modelo/
│   │   ├── Casilla.java
│   │   ├── CasillaMina.java
│   │   ├── CasillaSegura.java
│   │   ├── Coordenada.java
│   │   ├── EstadoJuego.java
│   │   ├── Jugador.java
│   │   └── Tablero.java
│   │
│   ├── vista/
│   │   └── VistaConsola.java
│   │
│   ├── controlador/
│   │   └── JuegoController.java
│   │
│   ├── excepciones/
│   │   ├── CasillaMarcadaException.java
│   │   ├── CasillaYaDescubiertaException.java
│   │   └── CoordenadaInvalidaException.java
│   │
│   ├── persistencia/
│   │   ├── Guardable.java
│   │   └── GestorArchivo.java
│   │
│   └── Main.java
│
├── test/
│   ├── CasillaTest.java
│   └── TableroTest.java
│
├── datos/
│   └── partida.dat
│
├── lib/
│   └── junit-platform-console-standalone.jar
│
├── docs/
├── README.md
└── .gitignore
```

---

## Arquitectura MVC

El proyecto está organizado bajo el patrón **Modelo-Vista-Controlador**, separando la lógica del juego, la presentación en consola y el control de las acciones del usuario.

### Modelo

Contiene la lógica principal del juego:

```text
modelo/
├── Casilla.java
├── CasillaMina.java
├── CasillaSegura.java
├── Coordenada.java
├── EstadoJuego.java
├── Jugador.java
└── Tablero.java
```

### Vista

Contiene la interacción con el usuario mediante consola:

```text
vista/
└── VistaConsola.java
```

### Controlador

Coordina el flujo del juego y conecta el modelo con la vista:

```text
controlador/
└── JuegoController.java
```

---

## Conceptos de POO aplicados

### Clases y objetos

El proyecto utiliza clases para representar los elementos principales del juego, como el tablero, las casillas, el jugador y las coordenadas.

### Encapsulamiento

Los atributos principales se declaran como privados y se accede a ellos mediante métodos públicos.

Ejemplo:

```java
private boolean descubierta;
private boolean marcada;

public boolean estaDescubierta() {
    return descubierta;
}
```

### Herencia

La clase abstracta `Casilla` funciona como clase base para:

```text
Casilla
├── CasillaMina
└── CasillaSegura
```

### Polimorfismo

Las clases `CasillaMina` y `CasillaSegura` sobrescriben métodos como:

```java
contieneMina()
obtenerSimboloReal()
```

Cada tipo de casilla responde de forma diferente según su comportamiento.

### Interfaces

La interfaz `Guardable` define los métodos necesarios para guardar y cargar información:

```java
void guardar(Object objeto, String ruta);
Object cargar(String ruta);
```

### Excepciones personalizadas

El proyecto incluye excepciones propias para controlar errores específicos del juego:

```text
CasillaMarcadaException.java
CasillaYaDescubiertaException.java
CoordenadaInvalidaException.java
```

---

## Persistencia de datos

El juego permite guardar y cargar partidas mediante serialización binaria de objetos.

El archivo de guardado se genera en:

```text
datos/partida.dat
```

La clase encargada del guardado y carga de datos es:

```text
persistencia/GestorArchivo.java
```

---

## Pruebas unitarias

El proyecto incluye pruebas unitarias con JUnit.

Archivos de prueba:

```text
test/
├── CasillaTest.java
└── TableroTest.java
```

Las pruebas verifican:

- Estado inicial de una casilla.
- Marcado y desmarcado de casillas.
- Revelado de casillas seguras.
- Revelado de minas.
- Cantidad de minas en el tablero.
- Cantidad de filas y columnas.
- Condición de victoria.
- Manejo de excepciones en acciones inválidas.

---

## Requisitos

Para ejecutar el proyecto se necesita:

- Java instalado.
- IntelliJ IDEA, NetBeans o un IDE compatible con Java.
- JUnit Platform Console Standalone para ejecutar pruebas unitarias.

---

## Ejecución del proyecto

1. Clonar el repositorio:

```bash
git clone https://github.com/itsneicer69/POOEXAMEN.git
```

2. Abrir el proyecto en IntelliJ IDEA o NetBeans.

3. Marcar la carpeta `src` como **Sources Root**.

4. Marcar la carpeta `test` como **Test Sources Root**.

5. Ejecutar la clase principal:

```text
src/Main.java
```

---

## Ejemplo de ejecución

```text
====================================
        BUSCAMINAS POO - CONSOLA
====================================
1. Nueva partida
2. Cargar partida
3. Salir
====================================
Seleccione una opción:
```

Ejemplo de comandos durante la partida:

```text
R A5
M B10
G
S
```

---



---

## Autor

Proyecto desarrollado de forma individual para la asignatura **Programación Orientada a Objetos**.

**Autor:** Neicer Chulde

---

## Licencia

Este proyecto fue desarrollado con fines académicos.
