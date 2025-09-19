package com.nskhoa.udp;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class Server {
    private static final int PORT = 2082;

    private static DatagramSocket datagramSocket;

    private static DatagramPacket inPacket, outPacket;

    private static byte[] buffer = new byte[1024];

    public static void main(String[] args) {
        System.out.println("Opening port... \n");

        try {

            datagramSocket = new DatagramSocket(PORT);
        }
        catch (SocketException socketException) {
            System.out.println("Unable to attach to port! " + socketException.getMessage());
            System.exit(1);
        }
        do {
            handleClient();
        }
        while (true);
    }

    public static void handleClient() {
        try {
            String messageIn, messageOut;
            int numMessages = 0;
            InetAddress clientAddress = null;
            int clientPort;
            do {
                buffer = new byte[1024]; // Step 2: Create a buffer
                inPacket = new DatagramPacket(
                        buffer,
                        buffer.length
                ); // Step 3: Create a DatagramPacket for incoming datagrams
                datagramSocket.receive(inPacket); // Step 4: Accept an incoming datagram

                clientAddress = inPacket.getAddress(); // Step 5: Accept the sender's address from the packet
                clientPort = inPacket.getPort();

                messageIn = new String(
                        inPacket.getData(),
                        0,
                        inPacket.getLength()
                ); // Step 6: Retrieve the data from the buffer
                System.out.println("Message from Client " + ++numMessages + ": " + messageIn + " received.");
                numMessages++;
                messageOut = "Message " + numMessages + " from Server: " + messageIn + " received.";

                outPacket = new DatagramPacket(
                        messageOut.getBytes(),
                        messageOut.length(),
                        clientAddress,
                        clientPort
                ); // Step 7: Create the response datagram packet

                datagramSocket.send(outPacket); // Step 8: Send the response datagram packet
            }
            while (!messageIn.equals("***CLOSE***"));
        }
        catch (IOException ioException) {
            ioException.printStackTrace();
            System.out.println(ioException.getMessage());
        }
        finally {
            System.out.println("Closing connection... \n");
            datagramSocket.close();
        }

    }
}
