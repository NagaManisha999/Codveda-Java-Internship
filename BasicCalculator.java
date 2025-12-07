import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BasicCalculator extends JFrame implements ActionListener {

    // UI Components
    private JTextField input1, input2, resultField;
    private JButton addBtn, subBtn, mulBtn, divBtn;

    // Constructor → Creates GUI Window
    public BasicCalculator() {
        setTitle("Simple Calculator");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Input fields
        add(new JLabel("Enter First Number:"));
        input1 = new JTextField();
        add(input1);

        add(new JLabel("Enter Second Number:"));
        input2 = new JTextField();
        add(input2);

        // Buttons
        addBtn = new JButton("+ Add");
        subBtn = new JButton("- Subtract");
        mulBtn = new JButton("* Multiply");
        divBtn = new JButton("/ Divide");

        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        mulBtn.addActionListener(this);
        divBtn.addActionListener(this);

        add(addBtn);
        add(subBtn);
        add(mulBtn);
        add(divBtn);

        // Result field
        add(new JLabel("Result:"));
        resultField = new JTextField();
        resultField.setEditable(false);
        add(resultField);

        setVisible(true);  // SHOW WINDOW
    }

    // Handle button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(input1.getText());
            double n2 = Double.parseDouble(input2.getText());
            double result = 0;

            if (e.getSource() == addBtn) {
                result = n1 + n2;
            } else if (e.getSource() == subBtn) {
                result = n1 - n2;
            } else if (e.getSource() == mulBtn) {
                result = n1 * n2;
            } else if (e.getSource() == divBtn) {
                if (n2 == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
                    return;
                }
                result = n1 / n2;
            }

            resultField.setText(String.valueOf(result));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    // Main method → Runs the program
    public static void main(String[] args) {
        new BasicCalculator();  // Opens the popup window immediately
    }
}
