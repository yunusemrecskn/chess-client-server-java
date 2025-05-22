package Pieces;

public class Bishop extends Piece {
    public Bishop(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol, String[][] board) {
        if (Math.abs(fromRow - toRow) != Math.abs(fromCol - toCol)) return false;

        int rowStep = Integer.compare(toRow, fromRow);
        int colStep = Integer.compare(toCol, fromCol);
        int row = fromRow + rowStep;
        int col = fromCol + colStep;

        while (row != toRow && col != toCol) {
            if (!board[row][col].equals(".")) return false;
            row += rowStep;
            col += colStep;
        }

        String target = board[toRow][toCol];
        return target.equals(".") || isWhite != "♙♖♘♗♕♔".contains(target);
    }
}