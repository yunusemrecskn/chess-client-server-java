package Pieces;

public class Pawn extends Piece {

    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol, String[][] board) {
        int direction = isWhite ? -1 : 1;
        int startRow = isWhite ? 6 : 1;
        String target = board[toRow][toCol];

        if (fromCol == toCol && target.equals(".")) {
            if (fromRow + direction == toRow) return true;
            if (fromRow == startRow && fromRow + 2 * direction == toRow && board[fromRow + direction][fromCol].equals("."))
                return true;
        }

        if (Math.abs(fromCol - toCol) == 1 && fromRow + direction == toRow && !target.equals(".")) {
            boolean targetIsWhite = "♙♖♘♗♕♔".contains(target);
            return isWhite != targetIsWhite;
        }

        return false;
    }
}