package com.nskhoa.download_html_from_web;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

public class Main {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://www.oscaly.com");
            URLConnection urlConnection = url.openConnection();

            InputStream inputStream = urlConnection.getInputStream();
            ReadableByteChannel readableByteChannel = Channels.newChannel(inputStream);

            ByteBuffer byteBuffer = ByteBuffer.allocate(64);

            String line = null;
            while (readableByteChannel.read(byteBuffer) > 0) {
                byteBuffer.flip();
                while (byteBuffer.hasRemaining()) {
                    System.out.print((char) byteBuffer.get());
                }
                byteBuffer.clear();
            }
            readableByteChannel.close();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }
}
