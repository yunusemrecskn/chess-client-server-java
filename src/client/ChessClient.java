package client;

import common.ChessBoard;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;

public class ChessClient {
    public static void main(String[] args) {
        String serverIP = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(serverIP, port);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            // Renk ve giriş mesajı
            final String firstMessage = reader.readLine();  // örnek: "color white"
            final String myColor = firstMessage.split(" ")[1];

            if (firstMessage.startsWith("color")) {
                System.out.println("Senin rengin: " + myColor.toUpperCase());
            }

            AtomicReference<String> currentTurn = new AtomicReference<>("white");
            ChessBoard board = new ChessBoard();
            board.printBoard();

            Thread listener = new Thread(() -> {
                try {
                    String incoming;
                    while ((incoming = reader.readLine()) != null) {
                        System.out.println("\nRakip hamle yaptı: " + incoming);
                        String[] move = incoming.split(" ");
                        if (move.length == 2) {
                            board.move(move[0], move[1]);
                            board.printBoard();
                            currentTurn.set(myColor);  // sıra sende
                        }
                        System.out.print("Senin hamlen: ");
                    }
                } catch (IOException e) {
                    System.out.println("Bağlantı kesildi.");
                }
            });
            listener.start();

            while (true) {
                if (!currentTurn.get().equals(myColor)) {
                    Thread.sleep(200);
                    continue;
                }

                System.out.print("Senin hamlen: ");
                String input = scanner.nextLine();
                String[] move = input.trim().split(" ");

                if (move.length != 2) {
                    System.out.println("Hamle formatı: e2 e4");
                    continue;
                }

                if (board.move(move[0], move[1])) {
                    writer.println(input);
                    board.printBoard();
                    currentTurn.set(myColor.equals("white") ? "black" : "white");
                } else {
                    System.out.println("Geçersiz hamle.");
                }
            }

        } catch (IOException | InterruptedException e) {
            System.out.println("Sunucuya bağlanılamadı: " + e.getMessage());
        }
    }
}
