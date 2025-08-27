/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ISP;

/**
 *
 * @author luisc
 */
public class Main {
    public static void main(String[] args) {
        Trabajador humano = new Empleado();
        humano.trabajar();

        Comedor comedor = new Empleado();
        comedor.comer();

        Durmiente durmiente = new Empleado();
        durmiente.dormir();

        Trabajador maquina = new Robot();
        maquina.trabajar();
    }
}