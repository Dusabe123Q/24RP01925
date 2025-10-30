import java.awt.*;
import java.awt.event.*;

public class LoginAwt {
    public static void main(String[] args) {
        Frame frame = new Frame("Login page");
        frame.setSize(400, 250);
        frame.setLayout(null);
        frame.setBackground(Color.CYAN);

        // Components
        Label userLabel = new Label("USERNAME:");
        TextField userText = new TextField();
        Label passLabel = new Label("PASSWORD:");
        TextField passText = new TextField();
        Button loginButton = new Button("LOGIN");
        Button closeButton = new Button("X");

        // Positioning
        userLabel.setBounds(50, 60, 80, 30);
        userText.setBounds(150, 60, 200, 30);
        passLabel.setBounds(50, 100, 80, 30);
        passText.setBounds(150, 100, 200, 30);
        passText.setEchoChar('*');
        loginButton.setBounds(150, 150, 80, 30);
        closeButton.setBounds(370, 30, 20, 20);
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);

        // Add and actions
        frame.add(userLabel); frame.add(userText);
        frame.add(passLabel); frame.add(passText);
        frame.add(loginButton); frame.add(closeButton);
        closeButton.addActionListener(e -> frame.dispose());
        loginButton.addActionListener(e -> System.out.println("Login: " + userText.getText() + " / " + passText.getText()));

        frame.setVisible(true);
    }
}

