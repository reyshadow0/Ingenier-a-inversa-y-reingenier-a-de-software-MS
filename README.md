# Ingeniería inversa y reingeniería de AplicacionContable

Evaluación de Mantenimiento de Software (UTEQ). A partir de `AplicacionContable.jar`, que no tenía código fuente, se recuperó el código con JD-GUI, se corrigió el cálculo del IVA y se generó un nuevo `.jar`.

## Contenido

| Carpeta | Qué contiene |
| --- | --- |
| `AplicacionContable/` | Proyecto NetBeans completo (Java with Ant) con el código corregido |
| `jar/` | `AplicacionContable.jar` corregido |
| `capturas/` | Capturas del procedimiento |

## Abrir y ejecutar en Apache NetBeans

1. Clonar el repositorio o descargarlo como ZIP y descomprimirlo.
2. En NetBeans, `File > Open Project` y elegir la carpeta `AplicacionContable`.
3. `Run > Clean and Build Project` genera `dist/AplicacionContable.jar`.
4. `Run > Run Project` (F6) abre la aplicación.

Necesita un JDK 8 o superior. No usa librerías externas.

Para ejecutar el `.jar` sin NetBeans:

```
java -jar jar/AplicacionContable.jar
```

## El error

En `Calculadora.calcular` el IVA se calculaba sobre el subtotal, sin restar el descuento:

```java
BigDecimal bigDecimal5 = bigDecimal1.multiply(new BigDecimal("0.15")).setScale(2, RoundingMode.HALF_UP);
```

Ahora se calcula sobre la base imponible (subtotal menos descuento):

```java
BigDecimal iva = baseImponible.multiply(TASA_IVA).setScale(2, RoundingMode.HALF_UP);
```

| Prueba | Base imponible | IVA original | IVA corregido | Total original | Total corregido |
| --- | --- | --- | --- | --- | --- |
| Monitor, 125.00 x 4 | 450.00 | 75.00 | 67.50 | 525.00 | 517.50 |
| Teclado, 50.00 x 3 | 142.50 | 22.50 | 21.38 | 165.00 | 163.88 |
| Mouse, 20.00 x 2 (sin descuento) | 40.00 | 6.00 | 6.00 | 46.00 | 46.00 |
