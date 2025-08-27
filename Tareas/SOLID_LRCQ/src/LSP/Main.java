/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LSP;

/**
 *
 * @author luisc
 */
public class Main {
    public static void main(String[] args) {
        AveVoladora ave1 = new Gorrion();
        ave1.volar();

        Ave ave2 = new Pinguino();
        ave2.mostrar();

        AveVoladora ave3 = new Aguila();
        ave3.volar();

    }
}
