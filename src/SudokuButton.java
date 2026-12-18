import javax.swing.*;
import java.awt.*;

public class SudokuButton extends JButton {
    private final int button_size;

    public SudokuButton(int size) {
        // Gives the buttons colour, size and a border
        this.button_size = size;
        this.setPreferredSize(new Dimension(button_size, button_size));
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        this.setBackground(Color.WHITE);
    }
}
