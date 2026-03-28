import java.awt.*;
import javax.swing.*;

public class T4 {

    JFrame frame = new JFrame("T4");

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
        JMenuBar menuBar = new JMenuBar();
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

        mItem1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(panel("images/lion.jpg"), BorderLayout.CENTER);
            frame.add(menuBar, BorderLayout.NORTH);

            frame.revalidate();
            frame.repaint();
        });

        mItem2.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(panel("images/zebra.jpg"), BorderLayout.CENTER);
            frame.add(menuBar, BorderLayout.NORTH);

            frame.revalidate();
            frame.repaint();
        });

        mItem3.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(panel("images/wildDogs.jpg"), BorderLayout.CENTER);
            frame.add(menuBar, BorderLayout.NORTH);

            frame.revalidate();
            frame.repaint();
        });

        mItem4.addActionListener(e -> {
            System.out.println("Closing...");
            frame.add(menuBar, BorderLayout.NORTH);
            System.exit(0);
        });

        return menuBar;
    }

    public static void main(String[] args) {
        new T4();
    }
}
