/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OCP;

/**
 *
 * @author luisc
 */
class Circulo implements Figura {
    private double radio;
    public Circulo(double radio) { this.radio = radio; }
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
