import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends Frame implements ActionListener {
    
    TextField display;
    Button[] numberButtons = new Button[10];
    Button addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn, dotBtn;
    Panel panel;

    double num1 = 0, num2 = 0, result = 0;
    char operator;

    public CalculatorApp() {
       
        setTitle("Modern Java Calculator");
        setSize(400, 550);
        setLayout(null);
        setBackground(new Color(30, 30, 30)); // Dark Theme

        // डिस्प्ले (Display Screen)
        display = new TextField();
        display.setBounds(20, 50, 360, 70);
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setEditable(false);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        add(display);

       
        addBtn = new Button("+");
        subBtn = new Button("-");
        mulBtn = new Button("*");
        divBtn = new Button("/");
        dotBtn = new Button(".");
        eqBtn = new Button("=");
        clrBtn = new Button("C");

        Button[] opButtons = {addBtn, subBtn, mulBtn, divBtn, dotBtn, eqBtn, clrBtn};
        for(Button btn : opButtons) {
            btn.addActionListener(this);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setBackground(new Color(50, 50, 50));
            btn.setForeground(Color.WHITE);
        }

        for(int i=0; i<10; i++) {
            numberButtons[i] = new Button(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 20));
            numberButtons[i].setBackground(new Color(70, 70, 70));
            numberButtons[i].setForeground(Color.WHITE);
        }

       
        panel = new Panel();
        panel.setBounds(20, 140, 360, 380);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        panel.add(numberButtons[1]); panel.add(numberButtons[2]); panel.add(numberButtons[3]); panel.add(addBtn);
        panel.add(numberButtons[4]); panel.add(numberButtons[5]); panel.add(numberButtons[6]); panel.add(subBtn);
        panel.add(numberButtons[7]); panel.add(numberButtons[8]); panel.add(numberButtons[9]); panel.add(mulBtn);
        panel.add(clrBtn);           panel.add(numberButtons[0]); panel.add(eqBtn);           panel.add(divBtn);

        add(panel);

      
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for(int i=0; i<10; i++) {
            if(e.getSource() == numberButtons[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
            }
        }
        if(e.getSource() == clrBtn) {
            display.setText("");
        }
        if(e.getSource() == addBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }
        if(e.getSource() == subBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }
        if(e.getSource() == mulBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }
        if(e.getSource() == divBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }
        if(e.getSource() == eqBtn) {
            num2 = Double.parseDouble(display.getText());
            switch(operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
            }
            display.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new CalculatorApp();
    }
}
