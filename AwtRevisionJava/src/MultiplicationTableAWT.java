import java.awt.*;
import java.awt.event.*;

public class MultiplicationTableAWT extends Frame implements ActionListener {
    TextField inputField;
    TextArea outputArea;
    Button displayButton;

    public MultiplicationTableAWT() {
        setTitle("AWT Practice");
        setSize(300, 300);
        setLayout(new FlowLayout());

        inputField = new TextField(10);
        displayButton = new Button("DISPLAY");
        outputArea = new TextArea(10, 25);

        add(new Label("Enter a number:"));
        add(inputField);
        add(displayButton);
        add(outputArea);

        displayButton.addActionListener(this);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int num = Integer.parseInt(inputField.getText());
        outputArea.setText(""); // Clear previous output
        for (int i = 1; i <= 10; i++) {
            outputArea.append(num + " * " + i + " = " + (num * i) + "\n");
        }
    }

    public static void main(String[] args) {
        new MultiplicationTableAWT();
    }
}
