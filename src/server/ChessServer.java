package server;

import java.io.*;
import java.net.*;

public class ChessServer {
    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Sunucu başlatıldı. Port: " + port);

            // 2 client'ı sırayla kabul et
            Socket client1 = serverSocket.accept();
            System.out.println("Client 1 bağlandı: " + client1.getInetAddress());

            Socket client2 = serverSocket.accept();
            System.out.println("Client 2 bağlandı: " + client2.getInetAddress());

            // Giriş/çıkış akışlarını hazırla
            BufferedReader reader1 = new BufferedReader(new InputStreamReader(client1.getInputStream()));
            PrintWriter writer1 = new PrintWriter(client1.getOutputStream(), true);

            BufferedReader reader2 = new BufferedReader(new InputStreamReader(client2.getInputStream()));
            PrintWriter writer2 = new PrintWriter(client2.getOutputStream(), true);

            // 🎯 Renk bilgisi gönder (beyaz ilk bağlanana, siyah diğerine)
            writer1.println("color white");
            writer2.println("color black");

            // Client 1 için gelen mesajı Client 2’ye ileten thread
            Thread t1 = new Thread(() -> {
                try {
                    String line;
                    while ((line = reader1.readLine()) != null) {
                        System.out.println("Client1 → Client2: " + line);
                        writer2.println(line); // client2’ye ilet
                    }
                } catch (IOException e) {
                    System.out.println("Client 1 bağlantısı kesildi.");
                }
            });

            // Client 2 için gelen mesajı Client 1’e ileten thread
            Thread t2 = new Thread(() -> {
                try {
                    String line;
                    while ((line = reader2.readLine()) != null) {
                        System.out.println("Client2 → Client1: " + line);
                        writer1.println(line); // client1’e ilet
                    }
                } catch (IOException e) {
                    System.out.println("Client 2 bağlantısı kesildi.");
                }
            });

            // Thread'leri başlat
            t1.start();
            t2.start();

            // Bitmelerini bekle (gerekirse)
            t1.join();
            t2.join();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
