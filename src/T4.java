import javax.swing.*;
import java.awt.*;

public class T4 {

    public T4() {

        JFrame C = new JFrame("T4");

        C.setSize(750,750);


        C.setLayout(new BorderLayout());

        JPanel P1 = new JPanel();
        JPanel P2 = new JPanel();
        JPanel P3 = new JPanel();

        P1.setBackground(Color.GRAY);
        P2.setBackground(Color.RED);
        P3.setBackground(Color.YELLOW);


        C.add(P1, BorderLayout.NORTH);

        JMenuBar MENU1 = new JMenuBar();


        JMenu M2 = new JMenu("MENU");

        JMenuItem G1 = new JMenuItem("Blue Panel");
        JMenuItem G2 = new JMenuItem("Red Panel");
        JMenuItem G3 = new JMenuItem("Exit");

        M2.add(G1);
        M2.add(G2);


        MENU1.add(M2);

        C.add(P2, BorderLayout.CENTER);

        G1.addActionListener(e -> {
            C.getContentPane().removeAll();
            C.add(P1, BorderLayout.CENTER);

            C.revalidate();
        });

        G2.addActionListener(e -> {
            C.getContentPane().removeAll();
            C.add(P2, BorderLayout.CENTER);

            C.revalidate();
        });

        G3.addActionListener(e -> {
            System.out.println("Closing...");

        });

        C.setVisible(true);
    }


    public static void main(String[] args) {
        new T4();
    }
}