import javax.swing.*;
import java.awt.*;

public class Sudoku {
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

    // Constants
    private final static int GRID_LENGTH = 9;
    private final static int PANEL_LENGTH = 3;
    private final static int BUTTON_LENGTH = 3;

    // Arrays of panels and buttons
    private JPanel[][] panels = new JPanel[PANEL_LENGTH][PANEL_LENGTH];
    private SudokuButton[][] buttons = new SudokuButton[BUTTON_LENGTH][BUTTON_LENGTH];

    public Sudoku() {
        // Makes a frame and sets initial settings
        JFrame frame = new JFrame("Sudoku");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // How the buttons and panels should be laid out
        GridLayout panelGl = new GridLayout(PANEL_LENGTH, PANEL_LENGTH, 5, 5);
        GridLayout buttonGl = new GridLayout(BUTTON_LENGTH, BUTTON_LENGTH, 3, 3);

        // Makes the parent grid
        JPanel panelGrid = new JPanel(panelGl);

        // Add the small panels to `panelGrid`
        for (int gridRow = 0; gridRow < PANEL_LENGTH; gridRow++) {
            for (int gridCol = 0; gridCol < PANEL_LENGTH; gridCol++) {
                JPanel panel = new JPanel(buttonGl);
                panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                // Adds the panel to the parent grid
                panels[gridRow][gridCol] = panel;
                panelGrid.add(panel);



                // Add the buttons to the smaller panel
                for (int buttonRow = 0; buttonRow < BUTTON_LENGTH; buttonRow++) {
                    for (int buttonCol = 0; buttonCol < BUTTON_LENGTH; buttonCol++) {
                        SudokuButton number = new SudokuButton(40);
                        panel.add(number);
                        buttons[buttonRow][buttonCol] = number;

                    }
                }
            }
        }

        // Add it to the window
        frame.add(panelGrid);
        frame.pack();




    }

    public static void main(String[] args) {
        Sudoku game = new Sudoku();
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