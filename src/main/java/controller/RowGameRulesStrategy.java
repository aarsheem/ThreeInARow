package controller;

import model.RowGameModel;

/**
 * Abstract strategy defining the rules, win detection, and tie detection for 3x3 row games.
 */
public abstract class RowGameRulesStrategy {

    /**
     * Resets the board and legal moves in the given model according to the game rules.
     *
     * @param gameModel The game model to reset.
     */
    public abstract void reset(RowGameModel gameModel);

    /**
     * Applies a move at the given coordinates according to the game rules.
     *
     * @param gameModel The game model to update.
     * @param row The zero-based row index of the move.
     * @param col The zero-based column index of the move.
     */
    public abstract void move(RowGameModel gameModel, int row, int col);

    private boolean isWinDir(RowGameModel gameModel, int[] pos, int[] dir) {
        int row = pos[0];
        int col = pos[1];
        int rowDir = dir[0];
        int colDir = dir[1];
        String match = gameModel.getBlockContents(row,col);
        if (match.equals("")) {
            return false;
        }
        int count = 0;
        while (count < 3) {
            if (!gameModel.blocksData[row][col].getContents().equals(match)) {
                return false;
            }
            row += rowDir;
            col += colDir;
            count++;
        }
        return true;
    }

    /**
     * Checks whether any player has achieved three matching marks in a row, column, or diagonal.
     *
     * @param gameModel The game model to evaluate.
     * @return {@code true} if a winning line exists; {@code false} otherwise.
     */
    public boolean isWin(RowGameModel gameModel) {
        if (gameModel.getMovesLeft() > 4) {
            return false;
        }
        final int[] hor = {0, 1};
        final int[] vert = {1, 0};
        final int[] diag1 = {1, 1};
        final int[] diag2 = {1, -1};
        final int[] zero = {0, 0};
        int[] pos = zero.clone();
        for (int i = 0; i < 3; i++) {
            if (isWinDir(gameModel, pos, hor)) {
                return true;
            }
            pos[0]++;
        }
        pos = zero.clone();
        for (int i = 0; i < 3; i++) {
            if (isWinDir(gameModel, pos, vert)) {
                return true;
            }
            pos[1]++;
        }
        if (isWinDir(gameModel, zero, diag1)) {
            return true;
        }
        if (isWinDir(gameModel, new int[]{0, 2}, diag2)) {
            return true;
        }
        return false;
    }

    /**
     * Checks whether the game has ended in a tie (no moves remaining).
     *
     * @param gameModel The game model to evaluate.
     * @return {@code true} if no moves remain; {@code false} otherwise.
     */
    public boolean isTie(RowGameModel gameModel) {
        return gameModel.getMovesLeft() == 0;
    }
}

