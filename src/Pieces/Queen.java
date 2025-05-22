package Pieces;

public class Queen extends Piece {
    public Queen(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol, String[][] board) {
        Rook rook = new Rook(isWhite);
        Bishop bishop = new Bishop(isWhite);
        return rook.isValidMove(fromRow, fromCol, toRow, toCol, board)
            || bishop.isValidMove(fromRow, fromCol, toRow, toCol, board);
    }
}