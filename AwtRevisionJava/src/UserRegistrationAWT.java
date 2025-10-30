import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserRegistrationAWT extends WindowAdapter implements ActionListener {

    // AWT components
    Label lblUsername, lblPassword, lblResult;
    TextField tfUsername, tfPassword;
    Button btnSubmit;

    // Database credentials (use javauser now)
    String url = "jdbc:mariadb://localhost:3306/java"; // your DB name
    String dbUser = "javauser";                         // the new user
    String dbPassword = "12345";                        // password of javauser

    public UserRegistrationAWT() {
        // Create Frame
        Frame f = new Frame("User Registration Form");

        // Labels
        lblUsername = new Label("Username:");
        lblPassword = new Label("Password:");
        lblResult = new Label();

        // Text fields
        tfUsername = new TextField();
        tfPassword = new TextField();

        // Button
        btnSubmit = new Button("Submit");

        // Set positions
        lblUsername.setBounds(10, 40, 80, 20);
        tfUsername.setBounds(100, 40, 150, 20);

        lblPassword.setBounds(10, 70, 80, 20);
        tfPassword.setBounds(100, 70, 150, 20);

        btnSubmit.setBounds(10, 110, 100, 30);
        lblResult.setBounds(10, 150, 350, 20);

        // Add components to frame
        f.add(lblUsername);
        f.add(tfUsername);
        f.add(lblPassword);
        f.add(tfPassword);
        f.add(btnSubmit);
        f.add(lblResult);

        // Listeners
        f.addWindowListener(this);
        btnSubmit.addActionListener(this);

        // Frame settings
        f.setLayout(null);
        f.setSize(400, 300);
        f.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            String username = tfUsername.getText().trim();
            String password = tfPassword.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                lblResult.setText("Please enter both username and password.");
                return;
            }

            // Insert into database
            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {
                String sql = "INSERT INTO users(username, password) VALUES(?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ps.executeUpdate();

                lblResult.setText("User '" + username + "' registered successfully!");
                tfUsername.setText("");
                tfPassword.setText("");
            } catch (SQLException ex) {
                lblResult.setText("Database error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }

    public static void main(String[] args) {
        new UserRegistrationAWT();
    }
}
