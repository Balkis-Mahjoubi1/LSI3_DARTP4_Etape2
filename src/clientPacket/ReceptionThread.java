package clientPacket;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ReceptionThread extends Thread {
    private final DatagramSocket socket;
    private final byte[] buffer = new byte[1024];

    public ReceptionThread(DatagramSocket socket) {
        this.socket = socket;
    }
    @Override
    public void run() {
        try {
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("\n " + message);
                System.out.print("Message : "); // Pour que le curseur reste propre
            }
        } catch (Exception e) {
            System.out.println(" Thread de réception arrêté.");
        }
    }
}

