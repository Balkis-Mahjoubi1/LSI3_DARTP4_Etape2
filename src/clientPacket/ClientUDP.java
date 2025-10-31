package clientPacket;

import java.net.*;
import java.util.Scanner;

public class ClientUDP {
    public static void main(String[] args) {
        final String SERVER_IP = "localhost";
        final int SERVER_PORT = 1234;

        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress serverAddress = InetAddress.getByName(SERVER_IP);
            Scanner sc = new Scanner(System.in);

            System.out.print("Entrez votre nom d'utilisateur : ");
            String username = sc.nextLine();

            // Démarrage du thread de réception
            ReceptionThread receptionThread = new ReceptionThread(socket);
            receptionThread.start();

            // Boucle d'envoi de messages
            while (true) {
                System.out.print("Message : ");
                String msg = sc.nextLine();
                String fullMessage = "[" + username + "] : " + msg;

                byte[] buffer = fullMessage.getBytes();
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, serverAddress, SERVER_PORT);
                socket.send(packet);
            }

        } catch (Exception e) {
            System.err.println(" Erreur client : " + e.getMessage());
        }
    }
}
