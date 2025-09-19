package com.nskhoa.tcpid;

import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class ClientSide {
    private static InetAddress host;

    private static final int PORT = 1234;

    public static void main(String[] args) {
        try {
            // Step 1: Get the local host address
            host = InetAddress.getLocalHost();
            System.out.println("Local host: " + host);
        }
        catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }

        accessServer();
    }

    private static void accessServer() {
        Socket link = null;

        try {
            // Step 2: Create a Socket to connect to the server
            link = new Socket(host, PORT);
            Scanner input = new Scanner(link.getInputStream());

            // Step 3: Create a Scanner and PrintWriter for communication
            PrintWriter output = new PrintWriter(link.getOutputStream(), true);
            Scanner userEntry = new Scanner(System.in);
            String message, response;

            // Step 4: Send and receive messages
            do {
                System.out.print("Enter message: ");
                message = userEntry.nextLine();
                output.println(message);
                response = input.nextLine();
                System.out.println("\tSERVER> " + response);
            }
            while (!message.equals("***CLOSE***"));
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unable to connect to server! " + e.getMessage());
            System.exit(1);
        }
        finally {
            try {
                System.out.println("Closing connection...");
                link.close();
            }
            catch (Exception e) {
                e.printStackTrace();
                System.out.println("Unable to close connection! " + e.getMessage());
                System.exit(1);
            }
        }

    }
}
