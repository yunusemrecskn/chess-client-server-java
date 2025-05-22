package client;

import common.ChessBoard;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicReference;

public class ChessGUIClient extends Application {

    private static final int TILE_SIZE = 80;
    private GridPane grid;
    private ChessBoard chessBoard;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private String myColor = "";
    private String currentTurn = "white";
    private PrintWriter writer;

    @Override
    public void start(Stage primaryStage) throws Exception {
        chessBoard = new ChessBoard();
        grid = new GridPane();

        connectToServer();

        VBox root = new VBox();
        root.getChildren().addAll(new Label("Satranç Oyunu - JavaFX Client (" + myColor + ")"), grid);

        drawBoard();

        Scene scene = new Scene(root);
        primaryStage.setTitle("Satranç Client - " + myColor.toUpperCase());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void connectToServer() {
        try {
            Socket socket = new Socket("localhost", 5000);
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            // Renk bilgisi al
            String firstLine = reader.readLine();
            if (firstLine.startsWith("color")) {
                myColor = firstLine.split(" ")[1];
            }

            // Rakip hamlelerini dinle
            Thread listener = new Thread(() -> {
                try {
                    String incoming;
                    while ((incoming = reader.readLine()) != null) {
                        String[] parts = incoming.trim().split(" ");
                        if (parts.length == 2) {
                            String from = parts[0];
                            String to = parts[1];
                            Platform.runLater(() -> {
                                chessBoard.move(from, to);
                                drawBoard();
                                currentTurn = myColor;
                            });
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Sunucudan bağlantı kesildi.");
                }
            });
            listener.setDaemon(true);
            listener.start();

        } catch (IOException e) {
            System.out.println("Sunucuya bağlanılamadı: " + e.getMessage());
        }
    }

    private void drawBoard() {
        grid.getChildren().clear();
        String[][] board = chessBoard.getBoardState();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                StackPane cell = new StackPane();
                Rectangle square = new Rectangle(TILE_SIZE, TILE_SIZE);
                square.setFill((row + col) % 2 == 0 ? Color.BEIGE : Color.DARKGRAY);
                square.setStroke(Color.BLACK);

                Label pieceLabel = new Label(board[row][col]);
                pieceLabel.setStyle("-fx-font-size: 28px");

                int r = row, c = col;
                square.setOnMouseClicked(e -> {
                    if (!currentTurn.equals(myColor)) return;

                    if (e.getButton() == MouseButton.PRIMARY) {
                        if (selectedRow == -1) {
                            selectedRow = r;
                            selectedCol = c;
                        } else {
                            int toRow = r;
                            int toCol = c;
                            String from = "" + (char) ('a' + selectedCol) + (8 - selectedRow);
                            String to = "" + (char) ('a' + toCol) + (8 - toRow);

                            if (chessBoard.move(from, to)) {
                                writer.println(from + " " + to);
                                drawBoard();
                                currentTurn = myColor.equals("white") ? "black" : "white";
                            }
                            selectedRow = -1;
                            selectedCol = -1;
                        }
                    }
                });

                cell.getChildren().addAll(square, pieceLabel);
                grid.add(cell, col, row);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}