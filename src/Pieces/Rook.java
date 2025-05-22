package Pieces;

public class Rook extends Piece {
    public Rook(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol, String[][] board) {
        if (fromRow != toRow && fromCol != toCol) return false;

        int rowStep = Integer.compare(toRow, fromRow);
        int colStep = Integer.compare(toCol, fromCol);
        int row = fromRow + rowStep;
        int col = fromCol + colStep;

        while (row != toRow || col != toCol) {
            if (!board[row][col].equals(".")) return false;
            row += rowStep;
            col += colStep;
        }

        String target = board[toRow][toCol];
        return target.equals(".") || isWhite != "♙♖♘♗♕♔".contains(target);
    }
}