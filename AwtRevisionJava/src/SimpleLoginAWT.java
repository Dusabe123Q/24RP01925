import java.awt.*;
import java.awt.event.*;

public class SimpleLoginAWT extends Frame implements ActionListener {
    TextField userField = new TextField(15);
    TextField passField = new TextField(15);
    Button loginBtn = new Button("LOGIN");

    public SimpleLoginAWT() {
        setTitle("AWT Practice");
        setSize(300, 200);
        setLayout(new GridLayout(4, 1));

        Panel title = new Panel();
        title.add(new Label("SIMPLE JAVA AWT LAYOUT"));

        Panel loginPanel = new Panel(new GridLayout(2, 2));
        loginPanel.add(new Label("Username:"));
        loginPanel.add(userField);
        loginPanel.add(new Label("Password:"));
        loginPanel.add(passField);
        passField.setEchoChar('*');

        Panel buttonPanel = new Panel();
        buttonPanel.add(loginBtn);

        add(title);
        add(new Label("LOGIN PAGE", Label.CENTER));
        add(loginPanel);
        add(buttonPanel);

        loginBtn.addActionListener(this);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String user = userField.getText();
        String pass = passField.getText();
        System.out.println("Username: " + user + ", Password: " + pass);
    }

    public static void main(String[] args) {
        new SimpleLoginAWT();
    }
}

