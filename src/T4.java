import java.awt.*;
import javax.swing.*;

public class T4 {

    JFrame frame = new JFrame("T4");
    JMenuBar menuBar;

    public T4() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 750);
        frame.setLayout(new BorderLayout());
        frame.add(homePanel(), BorderLayout.CENTER);
        frame.add(menu(), BorderLayout.NORTH);
        frame.setVisible(true);
    }

    JPanel homePanel() {
        JPanel homePanel = new JPanel();
        homePanel.setBackground(Color.BLACK);

        JLabel homeLabel = new JLabel(
            "Welcome to Main Page, you can toggle the options above"
        );
        homeLabel.setForeground(Color.WHITE);
        homePanel.add(homeLabel);

        ImageIcon image = new ImageIcon("images/NG.jpg");
        Image scaledImage = image
            .getImage()
            .getScaledInstance(200, -1, Image.SCALE_SMOOTH);

        homeLabel.setIcon(new ImageIcon(scaledImage));
        return homePanel;
    }

    JPanel panel(String path) {
        JPanel panel = new JPanel();
        JLabel imageBox = new JLabel();

        ImageIcon image = new ImageIcon(path);
        Image scaledImage = image
            .getImage()
            .getScaledInstance(500, -1, Image.SCALE_SMOOTH);
        imageBox.setIcon(new ImageIcon(scaledImage));

        panel.add(imageBox);
        panel.setBackground(Color.BLACK);
        return panel;
    }

    JMenuBar menu() {
        menuBar = new JMenuBar();
        JMenu menu = new JMenu("Images of Animals");

        JMenuItem mItem1 = new JMenuItem("Lion");
        JMenuItem mItem2 = new JMenuItem("Zerbea");
        JMenuItem mItem3 = new JMenuItem("Wild dogs");
        JMenuItem mItem4 = new JMenuItem("Exit");

        menu.add(mItem1);
        menu.add(mItem2);
        menu.add(mItem3);
        menu.add(mItem4);

        menuBar.add(menu);

        logic(mItem1, "images/lion.jpg", false);
        logic(mItem2, "images/zebra.jpg", false);
        logic(mItem3, "images/wildDogs.jpg", false);
        logic(mItem4, "", true);

        return menuBar;
    }

    void logic(JMenuItem jitem, String path, boolean exit) {
        if (!exit) {
            jitem.addActionListener(e -> {
                frame.getContentPane().removeAll();
                frame.add(panel(path), BorderLayout.CENTER);
                frame.add(menuBar, BorderLayout.NORTH);

                frame.revalidate();
                frame.repaint();
            });
        } else {
            jitem.addActionListener(e -> {
                System.exit(0);
            });
        }
    }

    public static void main(String[] args) {
        new T4();
    }
}
