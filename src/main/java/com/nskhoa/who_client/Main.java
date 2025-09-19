package com.nskhoa.who_client;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class Main {
    //whois.internic.net:43
    public static void main(String[] args) {
        if (args.length < 1) {
            return;
        }
        String domainName = args[0];
        int port = 43;

        String hostname = "whois.internic.net";
        try (Socket socket = new Socket(hostname, port)) {
            OutputStream outputStream = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(outputStream, true);
            writer.println(domainName);

            InputStream input = socket.getInputStream();

            BufferedReader  reader = new BufferedReader(new InputStreamReader(input));

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (UnknownHostException e) {
            System.out.println("ERROR : " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("ERROR : " + e.getMessage());
        }
    }
}
