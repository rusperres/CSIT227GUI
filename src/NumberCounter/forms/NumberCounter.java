package NumberCounter.forms;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberCounter extends JFrame {
    private JPanel display_panel;
    private JPanel buttons_panel;
    private JButton decreaseButton;
    private JButton increaseButton;
    private JLabel countLabel;
    private JPanel contentPane;
    private int num = 0;
    public NumberCounter() {
        setTitle("Number Counter");
        setContentPane(contentPane);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setSize(300, 200);
        setLocationRelativeTo(null);

        decreaseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                countLabel.setText(String.format("%d", --num));
            }
        });
        increaseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                countLabel.setText(String.format("%d", ++num));
            }
        });

        setVisible(true);

    }
}
