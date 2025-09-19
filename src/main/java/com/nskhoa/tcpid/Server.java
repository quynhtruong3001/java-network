package com.nskhoa.tcpid;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    private static ServerSocket serverSocket;

    private static final int PORT = 1234;

    public static void main(String[] args) {
        System.out.println("OPENING PORT " + PORT + "\n");
        try {
            // Step 1: Create a ServerSocket object
            serverSocket = new ServerSocket(PORT);

        }
        catch (IOException e) {
            System.out.println("Unable to attach to port! " + e.getMessage());
            System.exit(1);
        }
        do {
            handleClient();
        }
        while (true);
    }

    private static void handleClient() {
        Socket link = null;
        try {
            // Step 2: Accept a connection from a client
            link = serverSocket.accept();

            // Step 3: Create Scanner and PrintWriter objects for communication
            Scanner input = new Scanner(link.getInputStream());
            PrintWriter output = new PrintWriter(link.getOutputStream(), true);

            int numMessages = 0;
            String message = input.nextLine();

            // Step 4: Process messages from the client
            while (!message.equals("***CLOSE***")) {
                numMessages++;
                System.out.println("Message from Client" + numMessages + ": " + message + " received.");
                output.println("Message " + numMessages + "from Server: " + message + " received.");
                message = input.nextLine();
            }
            output.println(numMessages + " messages received.");
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.println("Unable to process client request! " + e.getMessage());
        }
        finally {
            try {
                System.out.println("Closing connection...");
                link.close();
            }
            catch (IOException e) {
                e.printStackTrace();
                System.out.println("Unable to close connection! " + e.getMessage());
            }
        }
    }
}
