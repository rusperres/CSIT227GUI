package NumberCounter;

import NumberCounter.forms.NumberCounter;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                NumberCounter numberCounter = new NumberCounter();
                numberCounter.setVisible(true);

            }
        });
    }
}
