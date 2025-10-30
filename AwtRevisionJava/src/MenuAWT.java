import java.awt.*;
import java.awt.event.*;

public class MenuAWT extends Frame implements ActionListener {
    CardLayout cards = new CardLayout();
    Panel cardPanel = new Panel();

    public MenuAWT() {
        setTitle("AWT MENU Practice");
        setSize(400, 300);
        setLayout(new BorderLayout());

        // Menu bar setup
        MenuBar mb = new MenuBar();
        Menu pages = new Menu("Pages");
        MenuItem loginItem = new MenuItem("login");
        MenuItem studentItem = new MenuItem("student");
        pages.add(loginItem);
        pages.add(studentItem);
        mb.add(pages);
        mb.add(new Menu("Edit"));
        mb.add(new Menu("Help"));
        setMenuBar(mb);

        // Card layout panels
        cardPanel.setLayout(cards);

        // LOGIN PAGE
        Panel loginPage = new Panel(new GridLayout(3, 2));
        loginPage.add(new Label("Username:"));
        loginPage.add(new TextField());
        loginPage.add(new Label("Password:"));
        TextField pass = new TextField();
        pass.setEchoChar('*');
        loginPage.add(pass);
        loginPage.add(new Label(""));
        loginPage.add(new Button("LOGIN"));

        // STUDENT PAGE
        Panel studentPage = new Panel();
        studentPage.add(new Label("Welcome to STUDENT PAGE"));

        cardPanel.add(loginPage, "login");
        cardPanel.add(studentPage, "student");

        add(cardPanel, BorderLayout.CENTER);

        // Actions
        loginItem.addActionListener(this);
        studentItem.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        cards.show(cardPanel, cmd);
    }

    public static void main(String[] args) {
        new MenuAWT();
    }
}

