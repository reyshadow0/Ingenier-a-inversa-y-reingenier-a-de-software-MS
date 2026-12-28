package contable;

import java.math.BigDecimal;

public class Factura {

    public final BigDecimal subtotal;
    public final BigDecimal descuento;
    public final BigDecimal baseImponible;
    public final BigDecimal iva;
    public final BigDecimal total;

    public Factura(BigDecimal subtotal, BigDecimal descuento, BigDecimal baseImponible, BigDecimal iva) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.baseImponible = baseImponible;
        this.iva = iva;
        this.total = baseImponible.add(iva);
    }
}
