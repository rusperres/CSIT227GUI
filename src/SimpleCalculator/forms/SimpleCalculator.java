package SimpleCalculator.forms;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleCalculator extends JFrame {

    private JTextField tfNumber1;
    private JTextField tfNumber2;
    private JComboBox<SimpleCalculator.Operation> cbOperations;
    private JButton btnCompute;
    private JLabel lblResult;
    private JPanel contentPane;

    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);

        pack();
        setSize(500, 200);
        setLocationRelativeTo(null);
        populateComboBox();
        setVisible(true);

        btnCompute.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (tfNumber1.getText().equals("") || tfNumber2.getText().equals("") ||
                        !Character.isDigit(tfNumber1.getText().charAt(0)) || !Character.isDigit(tfNumber2.getText().charAt(0))||
                        (cbOperations.getSelectedItem().equals(Operation.DIV) && tfNumber2.getText().equals("0"))
                ) {
                    lblResult.setText("Invalid Input");
                    return;
                }
                int answer = 0;
                if(cbOperations.getSelectedItem().equals(Operation.ADD)){
                    answer = Integer.parseInt(tfNumber1.getText())+Integer.parseInt(tfNumber2.getText());
                }
                if(cbOperations.getSelectedItem().equals(Operation.SUB)){
                    answer = Integer.parseInt(tfNumber1.getText())-Integer.parseInt(tfNumber2.getText());
                }
                if(cbOperations.getSelectedItem().equals(Operation.MUL)){
                    answer = Integer.parseInt(tfNumber1.getText())*Integer.parseInt(tfNumber2.getText());
                }
                if(cbOperations.getSelectedItem().equals(Operation.DIV)){
                    answer = Integer.parseInt(tfNumber1.getText())/Integer.parseInt(tfNumber2.getText());
                }

                lblResult.setText(String.format("%d",answer));
            }
        });
    }

    public void populateComboBox(){
        DefaultComboBoxModel<Operation> model = (DefaultComboBoxModel<Operation>) cbOperations.getModel();
        for (Operation operation : Operation.values()){
            model.addElement(operation);
        }
    }
    public enum Operation {
        ADD("+"),
        SUB("-"),
        MUL("*"),
        DIV("/");
        private String symbol;
        Operation(String symbol){
            this.symbol = symbol;
        }
        @Override
        public String toString(){
            return symbol;
        }
    }
}
