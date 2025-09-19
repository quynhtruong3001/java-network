package com.nskhoa.timeserver;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Date;

public class Server {
    public static void main(String[] args) {
        System.out.println("Time Server is running...");

        try {
            ServerSocketChannel serverSocketChannel = ServerSocketChannel.open();
            serverSocketChannel
                    .socket()
                    .bind(new InetSocketAddress(5000));
            while (true) {
                System.out.println("Waiting for a client...");
                SocketChannel socketChannel = serverSocketChannel.accept();
                if (socketChannel != null) {
                    String dateTimeMessage = "DATE : " + new Date(System.currentTimeMillis());
                    ByteBuffer buffer = ByteBuffer.allocate(64);
                    buffer.put(dateTimeMessage.getBytes());
                    buffer.flip();
                    while (buffer.hasRemaining()) {
                        socketChannel.write(buffer);
                    }
                    System.out.println("Message sent to client: " + dateTimeMessage);
                    socketChannel.close();
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.println("Unable to start the server! " + e.getMessage());
        }
        finally {
            System.out.println("Server is shutting down...");
        }
    }
}
