/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DIP;

/**
 *
 * @author luisc
 */
public class Main {
    public static void main(String[] args) {
        Notificador notificador1 = new Notificador(new EmailServicio());
        notificador1.notificar("Hola Carlos, tienes una alerta por Email.");

        Notificador notificador2 = new Notificador(new TelegramServicio());
        notificador2.notificar("Hola Luis, tienes una alerta por Telegram.");
    }
}
