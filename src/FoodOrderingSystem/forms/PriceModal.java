package FoodOrderingSystem.forms;

import javax.swing.*;

public class PriceModal extends JFrame {
    private JLabel message;
    private JPanel contentPane;

    public PriceModal(String message) {
        setContentPane(contentPane);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setSize(200, 50);
        setLocationRelativeTo(null);
        this.message.setText(message);
        setVisible(true);
    }
}
