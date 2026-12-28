package contable;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculadora {

    private static final BigDecimal TASA_IVA = new BigDecimal("0.15");

    public Factura calcular(BigDecimal precio, int cantidad) {
        if (precio.signum() <= 0 || cantidad <= 0) {
            throw new IllegalArgumentException("Ingrese valores positivos.");
        }

        BigDecimal subtotal = precio.multiply(BigDecimal.valueOf(cantidad)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal porcentajeDescuento = obtenerPorcentajeDescuento(subtotal);
        BigDecimal descuento = subtotal.multiply(porcentajeDescuento).setScale(2, RoundingMode.HALF_UP);
        BigDecimal baseImponible = subtotal.subtract(descuento);

        // Correccion: el IVA se calcula sobre la base imponible (subtotal - descuento).
        // En la version original se multiplicaba el subtotal por 0.15.
        BigDecimal iva = baseImponible.multiply(TASA_IVA).setScale(2, RoundingMode.HALF_UP);

        return new Factura(subtotal, descuento, baseImponible, iva);
    }

    private BigDecimal obtenerPorcentajeDescuento(BigDecimal subtotal) {
        if (subtotal.compareTo(new BigDecimal("500")) >= 0) {
            return new BigDecimal("0.10");
        }
        if (subtotal.compareTo(new BigDecimal("100")) >= 0) {
            return new BigDecimal("0.05");
        }
        return BigDecimal.ZERO;
    }
}
