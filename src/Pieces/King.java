package Pieces;

public class King extends Piece {
    public King(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol, String[][] board) {
        int rowDiff = Math.abs(fromRow - toRow);
        int colDiff = Math.abs(fromCol - toCol);

        if (rowDiff <= 1 && colDiff <= 1) {
            String target = board[toRow][toCol];
            return target.equals(".") || isWhite != "♙♖♘♗♕♔".contains(target);
        }

        return false;
    }
}