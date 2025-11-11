import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    // Declare components
    private JTextField display;
    private String currentInput = "";
    private double result = 0;
    private String lastOperator = "=";

    // Constructor to set up the GUI
    public Calculator() {
        // Set up the JFrame
        setTitle("Simple Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display field (to show input and result)
        display = new JTextField();
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        // Button labels
        String[] buttonLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        // Create and add buttons to the panel
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.PLAIN, 24));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
    }

    // Handle button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        // If user presses a number or operator, append to the input
        if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
            currentInput += command;
            display.setText(currentInput);
        }
        // If user presses 'C', clear the display
        else if (command.equals("C")) {
            currentInput = "";
            result = 0;
            lastOperator = "=";
            display.setText("");
        }
        // If user presses '=', calculate the result
        else if (command.equals("=")) {
            calculate(Double.parseDouble(currentInput));
            display.setText(String.valueOf(result));
            currentInput = "";
            lastOperator = "=";
        }
        // If user presses an operator (+, -, *, /), perform the calculation
        else {
            if (!currentInput.isEmpty()) {
                calculate(Double.parseDouble(currentInput));
                currentInput = "";
            }
            lastOperator = command;
        }
    }

    // Perform the calculation based on the last operator
    private void calculate(double number) {
        switch (lastOperator) {
            case "+":
                result += number;
                break;
            case "-":
                result -= number;
                break;
            case "*":
                result *= number;
                break;
            case "/":
                if (number != 0) {
                    result /= number;
                } else {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
                    result = 0;
                }
                break;
            case "=":
                result = number;
                break;
        }
    }

    // Main method to launch the calculator
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create and show the calculator window
                Calculator calculator = new Calculator();
                calculator.setVisible(true);
            }
        });
    }
}
