public class Main {
    private static int[][] solvedBoard = {
            {5, 8, 3, 9, 7, 2, 6, 1, 4},
            {7, 9, 2, 6, 4, 1, 3, 5, 8},
            {4, 1, 6, 8, 3, 5, 9, 7, 2},
            {1, 2, 4, 3, 6, 8, 5, 9, 7},
            {6, 5, 8, 2, 9, 7, 4, 3, 1},
            {9, 3, 7, 1, 5, 4, 8, 2, 6},
            {3, 7, 9, 4, 1, 6, 2, 8, 5},
            {2, 6, 1, 5, 8, 3, 7, 4, 9},
            {8, 4, 5, 7, 2, 9, 1, 6, 3}
    };

    // Gives what values were already given, parallel to solvedBoard
    private static boolean[][] given = {
            {false, false, true,  false, false, true,  true,  true,  true},
            {false, false, true,  true,  true,  true,  false, false, true},
            {false, true,  true,  false, true,  true,  false, true,  false},
            {false, false, false, true,  false, false, false, true,  true},
            {true,  true,  false, false, false, true,  false, true,  true},
            {false, true,  true,  false, true,  true,  false, false, false},
            {false, true,  true,  false, false, true,  true,  false, false},
            {false, false, false, true,  true,  true,  true,  false, false},
            {true,  true,  false, false, true,  false, false, true,  false}
    };

    private final static int GRID_LENGTH = 9;


    public static void main(String[] args) {
        printGrid();
    }

    private static void printGrid() {
        // Iterates through the 2D arrays using rows and columns
        for (int row = 0; row < GRID_LENGTH; row++) {
            for (int col = 0; col < GRID_LENGTH; col++) {
                // Will print the number if it was given, otherwise it will leave it blank
                if (given[row][col]) {
                    System.out.print(solvedBoard[row][col] + " ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}