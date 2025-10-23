/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1facturas;

import javax.swing.JOptionPane;
// clase principal del vendedor// 
class Vendedor {

    // datos del vendedor//
    private String nombreVendedor = " Panchito carrasca ";
    private String codigo = "J84445";
    private String mes = "junio";
    private double totalFacturas = 0;
    private double comisiones = 0;
    private int puntos = 0;
    private int cantidadFacturas = 0;
// aqu inicia los procesos//
    private void iniciar() {
        int continuar = JOptionPane.showConfirmDialog(null, "ingresar factura");
        while (continuar == 0) {
            ingresarFactura();
            continuar = JOptionPane.showConfirmDialog(null, "Gusta ingresar otra factura?");
        }
        mostrarResumen(); // muestra al final un resume//
    }

    private void ingresarFactura() {
        String cliente = JOptionPane.showInputDialog("Nombre del cliente:");
        String cedula = JOptionPane.showInputDialog("Cédula del cliente:");
        int codigoFactura = Integer.parseInt(JOptionPane.showInputDialog("Código de factura:"));
        double monto = Double.parseDouble(JOptionPane.showInputDialog("Monto de la factura:"));

        int electricos = Integer.parseInt(JOptionPane.showInputDialog("Productos eléctricos:"));
        int automotrices = Integer.parseInt(JOptionPane.showInputDialog("Productos automotrices:"));
        int construccion = Integer.parseInt(JOptionPane.showInputDialog("Productos construcción:"));

        double bono = calcularBono(electricos, automotrices, construccion, monto);
        totalFacturas += monto;
        comisiones += bono;
        cantidadFacturas++;
    }

    private double calcularBono(int e, int a, int c, double monto) {
        double bono = 0;

        if (e > 0 && a > 0 && c > 0) {
            bono += monto * 0.10;
            puntos += 3;
            if (monto > 50000) {
                bono += 5000;
            }
        }

        if (e >= 3) {
            bono += monto * 0.04;
            puntos += 1;
        }

        if (a > 4) {
            bono += monto * 0.04;
            puntos += 1;
        }

        if (c > 5) {
            bono += monto * 0.08;
            puntos += 2;
        }

        if (monto > 50000) {
            bono += monto * 0.05;
            puntos += 1;
        }

        return bono;
    }
// muestra datos al final//
    private void mostrarResumen() {
        double bonoExtra = 0;
        if (cantidadFacturas > 3 || totalFacturas > 300000) {
            bonoExtra = 20000; // bono adicional xd// 
        }

        double totalComisiones = comisiones + bonoExtra;

        String resumen = "Agente Vendedor: " + nombreVendedor
                + "\nCódigo: " + codigo
                + "\nMes: " + mes
                + "\nFacturas totales: " + totalFacturas
                + "\nComisiones: " + totalComisiones
                + "\nPuntos obtenidos: " + puntos
                + "\nSucursal: Heredia";

        JOptionPane.showMessageDialog(null, resumen);
    }
}
