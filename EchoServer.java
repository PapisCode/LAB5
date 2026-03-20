import java.net.*;
import java.util.Scanner;

public class EchoServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(5000);
        byte[] buffer = new byte[1024];

        System.out.println("Quote Proxy Server is listening on port 5000...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            socket.receive(packet);

            String received = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Gabriel received: " + received);

            Scanner s = new Scanner(new URL("http://api.quotable.io/random?tags=technology").openStream());
            String webData = s.useDelimiter("\\A").next();
            s.close();

            byte[] responseData = webData.getBytes();

            DatagramPacket responsePacket = new DatagramPacket(
                responseData,
                responseData.length,
                packet.getAddress(),
                packet.getPort()
            );

            socket.send(responsePacket);
        }
    }
}