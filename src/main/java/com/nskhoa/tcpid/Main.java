package com.nskhoa.tcpid;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1092); // Step 1: Create a ServerSocket object

        Socket link = serverSocket.accept(); // Step 2: Accept a connection from a client

        Scanner input = new Scanner(link.getInputStream()); // Step 3: Create Scanner object for communication
        PrintWriter output = new PrintWriter(link.getOutputStream(), true); // Step 3: Create PrintWriter object for communication

        output.println("Awaiting for data..."); // Step 4: Send initial message to client
        String myInput = input.nextLine(); // Step 5: Read message from client

        System.out.println("Message from Client: " + myInput + " received."); // Step 6: Print message to console
        output.println("Message from Server: " + myInput + " received."); // Step 7: Send response to client
    }
}
