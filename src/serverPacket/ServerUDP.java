package serverPacket;

import java.net.*;
import java.util.*;

public class ServerUDP {
    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(1234);
        System.out.println("Serveur en attente sur le port 1234...");
        
        byte[] buffer = new byte[1024];
        List<SocketAddress> clients = new ArrayList<>();

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            serverSocket.receive(packet);
            
            String message = new String(packet.getData(), 0, packet.getLength());
            SocketAddress clientAddress = packet.getSocketAddress();

            if (!clients.contains(clientAddress)) {
                clients.add(clientAddress);
                System.out.println("Nouveau client : " + clientAddress);
            }

            System.out.println("Reçu de " + clientAddress + " → " + message);

            // Diffusion à tous les autres clients
            for (SocketAddress addr : clients) {
                if (!addr.equals(clientAddress)) {
                    DatagramPacket sendPacket =
                        new DatagramPacket(message.getBytes(), message.length(), addr);
                    serverSocket.send(sendPacket);
                }
            }
        }
    }
}
