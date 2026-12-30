# CalculadoraApp

Calculadora para Android que suma, resta, multiplica y divide dos números.

**Tecnologías:** Kotlin, Android Studio, vistas XML y Material Components.

## Qué hace

- Acepta números con decimales.
- Avisa si falta alguno de los dos números.
- Muestra un mensaje al intentar dividir entre 0.
- Quita los decimales cuando el resultado es entero: `4`, no `4.0`.
- El botón **Limpiar** borra los números y el resultado.

## Cómo ejecutarla

1. Clona el repositorio:

```bash
git clone https://github.com/JuanEsteban11l/CalculadoraApp.git
```

2. Abre la carpeta en una versión reciente de Android Studio, compatible con Android Gradle Plugin 9.
3. Elige un emulador o un teléfono con Android 7.0 (API 24) o superior y pulsa **Run**.

## Dónde está el código

| Archivo | Qué contiene |
|---|---|
| `app/src/main/java/com/example/calculadoraapp/MainActivity.kt` | Lectura de los números y operaciones |
| `app/src/main/res/layout/activity_main.xml` | Diseño de la pantalla |
| `app/src/main/res/values/strings.xml` | Textos de la aplicación |

## Mejoras pendientes

- Mostrar bien los resultados enteros mayores de 2 147 483 647.
- Avisar cuando se escribe solo un punto en lugar de un número.
- Añadir pruebas de las operaciones.
