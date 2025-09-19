package com.nskhoa.httpDownload;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        String fileURL = "https://www.coragi.com/wp-content/uploads/2021/06/JPG-File.png";
        Path currentPath = Paths.get("").toAbsolutePath();
        System.out.println("Current path: " + currentPath);

        try {
            HttpDownloader.downloadFile(fileURL, currentPath.toString());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
