/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SRP;

/**
 *
 * @author luisc
 */
class ReporteEmpleado {
    private CalculadoraSalario calculadora = new CalculadoraSalario();

    public void imprimir(Empleado empleado) {
        System.out.println("=== Reporte de Empleado ===");
        System.out.println("Nombre: " + empleado.getNombre());
        System.out.println("Salario Total: " + calculadora.calcularSalario(empleado));
    }
}