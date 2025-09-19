package com.nskhoa.global_time_NIST_server;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;

public class Main {
    public static void main(String[] args) {

        UDP(args);
        TCP(args);
    }

    public static void TCP(String[] args) {
        // NIST - National Institute of Standards and Technology
        // 13 TCP / UDP - Both are supported
        String hostname = "time.nist.gov";
        int port = 13; // Port 13 is used for the Daytime Protocol

        try (Socket socket = new Socket(hostname, port)) {
            InputStream input = socket.getInputStream();
            InputStreamReader reader = new InputStreamReader(input);
            int character;
            StringBuilder data = new StringBuilder();
            while ((character = reader.read()) != -1) {
                data.append((char) character);
            }
            System.out.println(data);
        }
        catch (UnknownHostException e) {
            System.out.println("ERROR : " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("ERROR : " + e.getMessage());
        }
    }

    public static void UDP(String[] args) {
        // NIST - National Institute of Standards and Technology
        // 13 TCP / UDP - Both are supported
        String hostname = "time.nist.gov";
        int port = 13; // Port 13 is used for the Daytime Protocol

        try (var datagramSocket = new DatagramSocket(port)) {
            datagramSocket.setSoTimeout(10000); // Set timeout to 10 seconds

            var sendData = new byte[1]; // Empty data to send
            var sendPacket = new DatagramPacket(
                    sendData, sendData.length,
                    InetAddress.getByName(hostname), port
            );
            datagramSocket.send(sendPacket);

            var receiveData = new byte[1024];
            var receivePacket = new DatagramPacket(receiveData, receiveData.length);
            datagramSocket.receive(receivePacket);

            String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println(response);
        }
        catch (UnknownHostException e) {
            System.out.println("ERROR : " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("ERROR : " + e.getMessage());
        }
    }
}
