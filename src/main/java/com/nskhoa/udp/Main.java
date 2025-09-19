package com.nskhoa.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        // Step 1: Create a DiagramSocket object
        DatagramSocket datagramSocket = new DatagramSocket(2082);

        // Step 2: Create a DatagramPacket object to receive incoming data
        byte[] buffer = new byte[1024];

        // Step 3: Create a DatagramPacket for the incoming datagrams
        DatagramPacket datagramPacket = new DatagramPacket(buffer, buffer.length);

        // Step 4: Accept an incoming datagram
        datagramSocket.receive(datagramPacket);

        // Step 5 Accept the sender's address and port from the packet
        InetAddress clientAddress = datagramPacket.getAddress();

        // Step 6 Retrieve the data from the buffer
        String message = new String(datagramPacket.getData(), 0, datagramPacket.getLength());

        // Step 7 Create the response datagram packet
        DatagramPacket outPacket = new DatagramPacket(
                message.getBytes(),
                                                      message.length(),
                                                      clientAddress,
                                                      datagramPacket.getPort()
        );

        // Step 8 Send the response datagram packet
        datagramSocket.send(outPacket);

        // Step 9 Close the DatagramSocket
//        datagramSocket.close();
    }
}
