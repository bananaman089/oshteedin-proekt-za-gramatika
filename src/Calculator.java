import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JFrame frame;
    JTextField textfield;
    JLabel label;

    JButton[] numberButtons = new JButton[10];
    JButton[] functionButtons = new JButton[9];
    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton, negButton;
    JPanel panel;

    Font myFont = new Font("Ink Free", Font.BOLD, 30);
    Font smallFont = new Font("Ink Free", Font.BOLD, 20);

    double num1 = 0, num2 = 0, result = 0;
    char operator = '\u0000';

    Calculator() {
        frame = new JFrame("Calculator");
        frame.setSize(420, 580);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.DARK_GRAY);

        label = new JLabel();
        label.setBounds(50, 10, 300, 30);
        label.setFont(smallFont);
        label.setForeground(Color.WHITE);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        frame.add(label);

        textfield = new JTextField();
        textfield.setBounds(50, 40, 300, 50);
        textfield.setFont(myFont);
        textfield.setEditable(false);
        textfield.setBackground(Color.WHITE);
        textfield.setHorizontalAlignment(SwingConstants.RIGHT);

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("Clr");
        negButton = new JButton("(-)");

        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = negButton;

        for (int i = 0; i < 9; i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
            functionButtons[i].setBackground(new Color(230, 230, 230));
        }

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
            numberButtons[i].setBackground(Color.WHITE);
        }

        negButton.setBounds(50, 460, 100, 50);
        delButton.setBounds(150, 460, 100, 50);
        clrButton.setBounds(250, 460, 100, 50);

        panel = new JPanel();
        panel.setBounds(50, 110, 300, 330);
        panel.setLayout(new GridLayout(4, 4, 10, 10));
        panel.setBackground(Color.DARK_GRAY);

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(divButton);

        frame.add(panel);
        frame.add(negButton);
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(textfield);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textfield.setText(textfield.getText().concat(String.valueOf(i)));
            }
        }

        if (e.getSource() == decButton) {
            if (!textfield.getText().contains(".")) {
                textfield.setText(textfield.getText().concat("."));
            }
        }

        if (e.getSource() == addButton || e.getSource() == subButton ||
                e.getSource() == mulButton || e.getSource() == divButton) {

            if(textfield.getText().isEmpty()) {
                if(operator != '\u0000') {
                    if (e.getSource() == addButton) operator = '+';
                    if (e.getSource() == subButton) operator = '-';
                    if (e.getSource() == mulButton) operator = '*';
                    if (e.getSource() == divButton) operator = '/';

                    String numStr = (num1 % 1 == 0) ? String.format("%.0f", num1) : String.valueOf(num1);
                    label.setText(numStr + " " + operator);
                }
                return;
            }

            double currentVal = Double.parseDouble(textfield.getText());

            if(operator != '\u0000') {
                switch(operator) {
                    case '+': num1 = num1 + currentVal; break;
                    case '-': num1 = num1 - currentVal; break;
                    case '*': num1 = num1 * currentVal; break;
                    case '/': num1 = num1 / currentVal; break;
                }
            } else {
                num1 = currentVal;
            }

            if (e.getSource() == addButton) operator = '+';
            if (e.getSource() == subButton) operator = '-';
            if (e.getSource() == mulButton) operator = '*';
            if (e.getSource() == divButton) operator = '/';

            String numStr = (num1 % 1 == 0) ? String.format("%.0f", num1) : String.valueOf(num1);
            label.setText(numStr + " " + operator);

            textfield.setText("");
        }

        if (e.getSource() == equButton) {
            if(textfield.getText().isEmpty()) return;

            num2 = Double.parseDouble(textfield.getText());

            String n1 = (num1 % 1 == 0) ? String.format("%.0f", num1) : String.valueOf(num1);
            String n2 = (num2 % 1 == 0) ? String.format("%.0f", num2) : String.valueOf(num2);

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if(num2 != 0) result = num1 / num2;
                    else result = 0;
                    break;
                default: result = num2;
            }

            if(operator != '\u0000') {
                label.setText(n1 + " " + operator + " " + n2 + " =");
            }

            textfield.setText(String.valueOf(result));
            num1 = result;
            operator = '\u0000';
        }

        if (e.getSource() == clrButton) {
            textfield.setText("");
            label.setText("");
            num1 = 0;
            num2 = 0;
            operator = '\u0000';
        }

        if (e.getSource() == delButton) {
            String string = textfield.getText();
            textfield.setText("");
            for (int i = 0; i < string.length() - 1; i++) {
                textfield.setText(textfield.getText() + string.charAt(i));
            }
        }

        if (e.getSource() == negButton) {
            if(textfield.getText().length() > 0) {
                double temp = Double.parseDouble(textfield.getText());
                temp *= -1;
                textfield.setText(String.valueOf(temp));
            }
        }
    }
}