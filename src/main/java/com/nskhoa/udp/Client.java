package com.nskhoa.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {

    private static InetAddress host;

    private static final int PORT = 2082;

    private static DatagramSocket datagramSocket;

    private static DatagramPacket inPacket, outPacket;

    private static byte[] buffer;

    public static void main(String[] args) {
        try {
            host = InetAddress.getLocalHost();

        }
        catch (UnknownHostException e) {
            System.out.println(
                    "Error: Unable to resolve host address! " + e.getMessage()
                              );
            System.exit(1);
        }

        accessServer();
    }

    public static void accessServer() {
        try {
            datagramSocket = new DatagramSocket();

            Scanner userEntry = new Scanner(System.in);
            String message = "", response = "";

            do {
                System.out.println("Enter message: ");
                message = userEntry.nextLine();
                if (!message.equals("***CLOSE***")) {
                    outPacket = new DatagramPacket(
                            message.getBytes(),
                            message.length(),
                            host,
                            PORT
                    ); // Step 1: Create the response datagram packet
                    datagramSocket.send(outPacket); // Step 2: Send the response datagram packet
                    buffer = new byte[1024]; // Step 2: Create a buffer
                    inPacket = new DatagramPacket(
                            buffer,
                            buffer.length
                    ); // Step 3: Create a DatagramPacket for incoming datagrams
                    datagramSocket.receive(inPacket); // Step 4: Accept an incoming datagram
                    response = new String(
                            inPacket.getData(),
                            0,
                            inPacket.getLength()
                    ); // Step 6: Retrieve the data from the buffer
                    System.out.println("Response from Server: " + response); // Step 7: Print the response to the console
                }
            }
            while (!message.equals("***CLOSE***"));
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }
        finally {
            System.out.println("\nClosing connection...");
            datagramSocket.close();
        }
    }
}
