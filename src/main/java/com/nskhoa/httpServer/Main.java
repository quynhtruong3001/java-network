package com.nskhoa.httpServer;

import java.io.*;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.net.UnknownHostException;

public class Main {
    public static void main(String[] args) throws MalformedURLException {
        if (args.length < 1) {
            return;
        }

        URL url = new URL(args[0]);

        assert url != null;

        // HTTP 80 - HTTPS 443
        String hostname = url.getHost();
        int port = 80;

        try (Socket socket = new Socket(hostname, port)) {

            OutputStream outputStream = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(outputStream, true);

            writer.println("HOST : " + hostname);
            writer.println("HEAD : " + url.getPath() + " HTTP/1.1");
            writer.println("USER AGENT : simple http client");
            writer.println("Accept : text/html");
            writer.println("Connection : close");

            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (UnknownHostException unknownHostException) {
            System.out.println("ERROR : " + unknownHostException.getMessage());
        }
        catch (IOException ioException) {
            System.out.println("ERROR : " + ioException.getMessage());
        }
    }
}
