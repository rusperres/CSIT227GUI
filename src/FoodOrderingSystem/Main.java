package FoodOrderingSystem;

import FoodOrderingSystem.forms.FoodOrderingSystem;
import FoodOrderingSystem.forms.OrderButtonListener;
import FoodOrderingSystem.forms.PriceModal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                FoodOrderingSystem foodOrderingSystem = new FoodOrderingSystem();
                foodOrderingSystem.setVisible(true);
            }
        });
    }
}