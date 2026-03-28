import java.awt.*;
import javax.swing.*;

public class T4 {

    public T4() {
        JFrame frame = new JFrame("T4");

        frame.setSize(750, 750);

        frame.setLayout(new BorderLayout());

        JPanel Panel1 = new JPanel();
        JPanel Panel2 = new JPanel();
        JPanel Panel3 = new JPanel();

        Panel1.setBackground(Color.GRAY);
        Panel2.setBackground(Color.RED);
        Panel3.setBackground(Color.YELLOW);

        frame.add(Panel1, BorderLayout.NORTH);

        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("MENU");

        JMenuItem mItem1 = new JMenuItem("Blue Panel");
        JMenuItem mItem2 = new JMenuItem("Red Panel");
        JMenuItem mItem3 = new JMenuItem("Exit");

        menu.add(mItem1);
        menu.add(mItem2);
        menu.add(mItem3);

        menuBar.add(menu);

        frame.add(menuBar, BorderLayout.NORTH);

        mItem1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(Panel1, BorderLayout.CENTER);
            frame.add(menuBar, BorderLayout.NORTH);

            frame.revalidate();
        });

        mItem2.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(Panel2, BorderLayout.CENTER);
            frame.add(menuBar, BorderLayout.NORTH);

            frame.revalidate();
        });

        mItem3.addActionListener(e -> {
            System.out.println("Closing...");
            frame.add(menuBar, BorderLayout.NORTH);
            System.exit(0);
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new T4();
    }
}
