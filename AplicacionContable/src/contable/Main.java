package contable;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::mostrar);
    }

    public static void mostrar() {
        JFrame ventana = new JFrame("Aplicacion de Facturacion Contable");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(12, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        JTextField campoProducto = new JTextField("Monitor");
        JTextField campoPrecio = new JTextField("125.00");
        JTextField campoCantidad = new JTextField("4");
        formulario.add(new JLabel("Producto"));
        formulario.add(campoProducto);
        formulario.add(new JLabel("Precio unitario ($)"));
        formulario.add(campoPrecio);
        formulario.add(new JLabel("Cantidad"));
        formulario.add(campoCantidad);

        JTextArea areaResultado = new JTextArea(7, 30);
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JButton botonCalcular = new JButton("Calcular factura");
        JButton botonLimpiar = new JButton("Limpiar");
        JButton botonSalir = new JButton("Salir");

        botonCalcular.addActionListener(evento -> {
            try {
                if (campoProducto.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Ingrese el producto.");
                }
                BigDecimal precio = new BigDecimal(campoPrecio.getText().trim().replace(',', '.'));
                int cantidad = Integer.parseInt(campoCantidad.getText().trim());
                Factura factura = new Calculadora().calcular(precio, cantidad);
                areaResultado.setText("Subtotal:       $" + factura.subtotal
                        + "\nDescuento:      $" + factura.descuento
                        + "\nBase imponible: $" + factura.baseImponible
                        + "\nIVA (15%):      $" + factura.iva
                        + "\nTotal:          $" + factura.total);
            } catch (IllegalArgumentException ex) {
                areaResultado.setText("");
                JOptionPane.showMessageDialog(ventana, "Verifique los datos ingresados.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        botonLimpiar.addActionListener(evento -> {
            campoProducto.setText("");
            campoPrecio.setText("");
            campoCantidad.setText("");
            areaResultado.setText("");
        });

        botonSalir.addActionListener(evento -> ventana.dispose());

        JPanel panelBotones = new JPanel();
        panelBotones.add(botonCalcular);
        panelBotones.add(botonLimpiar);
        panelBotones.add(botonSalir);

        contenido.add(formulario, BorderLayout.NORTH);
        contenido.add(new JScrollPane(areaResultado), BorderLayout.CENTER);
        contenido.add(panelBotones, BorderLayout.SOUTH);

        ventana.setContentPane(contenido);
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
