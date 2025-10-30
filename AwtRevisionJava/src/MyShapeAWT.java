import java.awt.*;
import java.awt.event.*;

public class MyShapeAWT extends Frame {
    public MyShapeAWT() {
        setTitle("My shapes");
        setSize(300, 300);
        setBackground(Color.WHITE);
        setLayout(null);

        // Red X close button
        Button closeButton = new Button("X");
        closeButton.setBounds(270, 30, 20, 20);
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);
        add(closeButton);
        closeButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    public void paint(Graphics g) {
        // Face outline
        g.setColor(Color.YELLOW);
        g.fillOval(70, 70, 150, 150);

        // Eyes
        g.setColor(Color.BLACK);
        g.fillOval(110, 120, 15, 15); // Left eye
        g.fillOval(170, 120, 15, 15); // Right eye

        // Smile
        g.drawArc(110, 150, 80, 40, 0, -180);
    }

    public static void main(String[] args) {
        new MyShapeAWT();
    }
}

