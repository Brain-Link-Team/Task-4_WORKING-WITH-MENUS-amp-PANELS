import javax.swing.*;
import java.awt.*;

public class T4 {

    public T4() {

        JFrame frame = new JFrame("T4");

        frame.setSize(750,750);


        frame.setLayout(new BorderLayout());

        JPanel P1 = new JPanel();
        JPanel P2 = new JPanel();
        JPanel P3 = new JPanel();

        P1.setBackground(Color.GRAY);
        P2.setBackground(Color.RED);
        P3.setBackground(Color.YELLOW);


        frame.add(P1, BorderLayout.NORTH);

        JMenuBar MENU1 = new JMenuBar();


        JMenu M2 = new JMenu("MENU");

        JMenuItem G1 = new JMenuItem("Blue Panel");
        JMenuItem G2 = new JMenuItem("Red Panel");
        JMenuItem G3 = new JMenuItem("Exit");

        M2.add(G1);
        M2.add(G2);


        MENU1.add(M2);

        frame.add(P2, BorderLayout.CENTER);

        G1.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(P1, BorderLayout.CENTER);

            frame.revalidate();
        });

        G2.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(P2, BorderLayout.CENTER);

            frame.revalidate();
        });

        G3.addActionListener(e -> {
            System.out.println("Closing...");

        });

        frame.setVisible(true);
    }


    public static void main(String[] args) {
        new T4();
    }
}
