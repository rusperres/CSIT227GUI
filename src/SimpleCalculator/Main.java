package SimpleCalculator;

import SimpleCalculator.forms.SimpleCalculator;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                SimpleCalculator simpleCalculator = new SimpleCalculator();
            }
        });
    }
}
