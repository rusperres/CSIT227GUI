package FoodOrderingSystem.forms;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FoodOrderingSystem extends JFrame {
    private JCheckBox cPizza;
    private JCheckBox cBurger;
    private JCheckBox cFries;
    private JCheckBox cSoftDrinks;
    private JCheckBox cTea;
    private JCheckBox cSundae;
    private JPanel contentPane;
    private JPanel titles_panel;
    private JPanel body_panel;
    private JPanel button_panel;
    private JPanel discounts_panel;
    private JPanel foods_panel;
    private JRadioButton rb15;
    private JRadioButton rb10;
    private JRadioButton rb5;
    private JRadioButton rbNone;
    private JButton btnOrder;



    public FoodOrderingSystem() {
        setTitle("Food Ordering System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        pack();
        setSize(400, 400);
        setLocationRelativeTo(null);

        btnOrder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                orderFood();
            }
        });
        rbNone.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rb5.setSelected(false);
                rb10.setSelected(false);
                rb15.setSelected(false);
            }
        });
        rb5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rbNone.setSelected(false);
                rb10.setSelected(false);
                rb15.setSelected(false);
            }
        });
        rb10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rbNone.setSelected(false);
                rb5.setSelected(false);
                rb15.setSelected(false);
            }
        });
        rb15.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rbNone.setSelected(false);
                rb5.setSelected(false);
                rb10.setSelected(false);
            }
        });

        setVisible(true);
    }

    public void orderFood() {
        double total = 0;
        if (cPizza.isSelected()) {
            total+=100;
        }
        if (cBurger.isSelected()) {
            total+=80;
        }
        if (cFries.isSelected()) {
            total+=65;
        }
        if (cSoftDrinks.isSelected()) {
            total+=55;
        }
        if (cTea.isSelected()) {
            total+=50;
        }
        if (cSundae.isSelected()) {
            total+=40;
        }
        if (rb5.isSelected()) {
            total-=total*0.05;
        }
        else if (rb10.isSelected()) {
            total-=total*0.10;
        }
        else if (rb15.isSelected()) {
            total-=total*0.15;
        }
        PriceModal priceModal = new PriceModal(String.format("The total price is Php %.2f", total));


    }

}
