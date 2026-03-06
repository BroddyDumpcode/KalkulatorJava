import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class Main extends JFrame implements ActionListener {

    JTextField display;
    JPanel panel;

    double num1 = 0;
    double num2 = 0;
    double result = 0;
    char operator;

    DecimalFormat format = new DecimalFormat("#,###.##");

    Main(){

        setTitle("Kalkulator Java");
        setSize(300,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        panel = new JPanel();
        panel.setLayout(new GridLayout(5,4,5,5));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0",".","=","+",
                "C"
        };

        for(String text : buttons){

            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);

            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String command = e.getActionCommand();

        if((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")){
            display.setText(display.getText() + command);
        }

        else if(command.equals("C")){
            display.setText("");
            num1 = 0;
            num2 = 0;
        }

        else if(command.equals("=")){

            num2 = Double.parseDouble(display.getText());

            switch(operator){
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
            }

            display.setText(format.format(result));
        }

        else{
            num1 = Double.parseDouble(display.getText());
            operator = command.charAt(0);
            display.setText("");
        }
    }

    public static void main(String[] args){
        new Main();
    }
}