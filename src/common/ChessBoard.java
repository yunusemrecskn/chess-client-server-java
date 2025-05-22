package common;

import Pieces.*;

public class ChessBoard {
    private Piece[][] board;

    public ChessBoard() {
        board = new Piece[8][8];
        setupBoard();
    }

    private void setupBoard() {
        // Siyah taşlar (üstte)
        board[0][0] = new Rook(false);
        board[0][1] = new Knight(false);
        board[0][2] = new Bishop(false);
        board[0][3] = new Queen(false);
        board[0][4] = new King(false);
        board[0][5] = new Bishop(false);
        board[0][6] = new Knight(false);
        board[0][7] = new Rook(false);
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn(false);
        }

        // Beyaz taşlar (altta)
        board[7][0] = new Rook(true);
        board[7][1] = new Knight(true);
        board[7][2] = new Bishop(true);
        board[7][3] = new Queen(true);
        board[7][4] = new King(true);
        board[7][5] = new Bishop(true);
        board[7][6] = new Knight(true);
        board[7][7] = new Rook(true);
        for (int i = 0; i < 8; i++) {
            board[6][i] = new Pawn(true);
        }
    }

    public boolean move(String from, String to) {
        int fromRow = 8 - Character.getNumericValue(from.charAt(1));
        int fromCol = from.charAt(0) - 'a';
        int toRow = 8 - Character.getNumericValue(to.charAt(1));
        int toCol = to.charAt(0) - 'a';

        if (!isValidCoord(fromRow, fromCol) || !isValidCoord(toRow, toCol)) {
            System.out.println("Geçersiz koordinat.");
            return false;
        }

        Piece piece = board[fromRow][fromCol];
        if (piece == null) {
            System.out.println("Bu karede taş yok.");
            return false;
        }

        if (!piece.isValidMove(fromRow, fromCol, toRow, toCol, getBoardState())) {
            System.out.println("Geçersiz hamle.");
            return false;
        }

        board[toRow][toCol] = piece;
        board[fromRow][fromCol] = null;
        return true;
    }

    public void printBoard() {
        for (int i = 0; i < 8; i++) {
            System.out.print((8 - i) + " ");
            for (int j = 0; j < 8; j++) {
                Piece piece = board[i][j];
                System.out.print((piece == null ? "." : getSymbol(piece)) + " ");
            }
            System.out.println();
        }
        System.out.println("  a b c d e f g h");
    }

    private boolean isValidCoord(int row, int col) {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    private String getSymbol(Piece piece) {
        if (piece instanceof Pawn) return piece.isWhite() ? "♙" : "♟";
        if (piece instanceof Rook) return piece.isWhite() ? "♖" : "♜";
        if (piece instanceof Knight) return piece.isWhite() ? "♘" : "♞";
        if (piece instanceof Bishop) return piece.isWhite() ? "♗" : "♝";
        if (piece instanceof Queen) return piece.isWhite() ? "♕" : "♛";
        if (piece instanceof King) return piece.isWhite() ? "♔" : "♚";
        return "?";
    }

    public String[][] getBoardState() {
        String[][] visual = new String[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                visual[i][j] = board[i][j] == null ? "." : getSymbol(board[i][j]);
            }
        }
        return visual;
    }
}