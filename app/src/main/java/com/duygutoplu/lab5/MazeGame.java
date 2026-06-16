package com.duygutoplu.lab5;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * The maze model: a 2D integer grid where each room encodes its open doors as
 * a bitmask, plus the player's current position and the set of visited rooms.
 *
 * Door bits (assignment definition):
 *   LEFT = 1, RIGHT = 2, UP = 4, DOWN = 8.
 * The start room additionally carries bit 16, which is NOT a door and is
 * masked off before any movement check. The exit room has the value 0;
 * stepping onto it finishes the game.
 *
 * Doors are one-way: a move is permitted purely by the current room's bits, so
 * the neighbour need not allow the way back. Moves that would leave the grid
 * are also refused.
 */
public class MazeGame {

    public static final int LEFT = 1;
    public static final int RIGHT = 2;
    public static final int UP = 4;
    public static final int DOWN = 8;
    public static final int START = 16;

    private static final int DOORS = LEFT | RIGHT | UP | DOWN;

    /** Mandatory 4x4 example; (1,0) = 28 = START(16) + UP|DOWN(12). */
    private static final int[][] GRID = {
            {10,  8, 10,  9},
            {28,  1,  0, 12},
            {12, 10,  9, 13},
            { 6,  5,  6,  5}
    };

    /** The four movement directions with their row/column deltas and door bit. */
    public enum Dir {
        LEFT_DIR(MazeGame.LEFT, 0, -1),
        RIGHT_DIR(MazeGame.RIGHT, 0, 1),
        UP_DIR(MazeGame.UP, -1, 0),
        DOWN_DIR(MazeGame.DOWN, 1, 0);

        final int bit, dRow, dCol;
        Dir(int bit, int dRow, int dCol) { this.bit = bit; this.dRow = dRow; this.dCol = dCol; }
    }

    /** Result of attempting a step. */
    public enum Step { BLOCKED, MOVED, EXIT }

    private int row;
    private int col;
    private int steps;
    private final Set<Integer> visited = new LinkedHashSet<>();

    public MazeGame() {
        reset();
    }

    public final void reset() {
        int[] start = findStart();
        row = start[0];
        col = start[1];
        steps = 0;
        visited.clear();
        visited.add(key(row, col));
    }

    public int rows() { return GRID.length; }
    public int cols() { return GRID[0].length; }
    public int row() { return row; }
    public int col() { return col; }
    public int steps() { return steps; }
    public int valueHere() { return GRID[row][col]; }

    public boolean visited(int r, int c) { return visited.contains(key(r, c)); }
    public boolean isPlayer(int r, int c) { return r == row && c == col; }

    /** True when the given direction is open from the current room and in bounds. */
    public boolean canGo(Dir dir) {
        if ((doorsOf(GRID[row][col]) & dir.bit) == 0) {
            return false;
        }
        int nr = row + dir.dRow;
        int nc = col + dir.dCol;
        return inside(nr, nc);
    }

    /** Attempts a step; updates state and reports what happened. */
    public Step go(Dir dir) {
        if (!canGo(dir)) {
            return Step.BLOCKED;
        }
        row += dir.dRow;
        col += dir.dCol;
        steps++;
        if (GRID[row][col] == 0) {
            return Step.EXIT;
        }
        visited.add(key(row, col));
        return Step.MOVED;
    }

    /** Visited rooms as a flat int array (for saving across rotation). */
    public int[] snapshotVisited() {
        int[] out = new int[visited.size()];
        int i = 0;
        for (int k : visited) {
            out[i++] = k;
        }
        return out;
    }

    /** Restores a previously saved position and visited set. */
    public void restore(int row, int col, int steps, int[] seen) {
        this.row = row;
        this.col = col;
        this.steps = steps;
        visited.clear();
        if (seen != null) {
            for (int k : seen) {
                visited.add(k);
            }
        }
        visited.add(key(row, col));
    }

    private int[] findStart() {
        for (int r = 0; r < rows(); r++) {
            for (int c = 0; c < cols(); c++) {
                if ((GRID[r][c] & START) != 0) {
                    return new int[]{r, c};
                }
            }
        }
        return new int[]{0, 0};
    }

    private int doorsOf(int value) { return value & DOORS; }
    private boolean inside(int r, int c) { return r >= 0 && r < rows() && c >= 0 && c < cols(); }
    private int key(int r, int c) { return r * cols() + c; }
}
