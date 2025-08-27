/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SRP;

/**
 *
 * @author luisc
 */
class CalculadoraSalario {
    public double calcularSalario(Empleado empleado) {
        return empleado.getSalarioBase() + (empleado.getHorasExtras() * 10);
    }
}
