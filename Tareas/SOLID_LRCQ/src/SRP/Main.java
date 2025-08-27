/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SRP;

/**
 *
 * @author luisc
 */
public class Main {
    public static void main(String[] args) {
        Empleado e = new Empleado("Carlos", 1000, 5);
        ReporteEmpleado reporte = new ReporteEmpleado();
        reporte.imprimir(e);
    }
}