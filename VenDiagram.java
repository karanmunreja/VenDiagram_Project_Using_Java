import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.util.HashSet;
import java.util.Set;
import java.util.*;


public class VenDiagram implements ActionListener {

    String s1[];
    String s2[];
    Font font = new Font("Arial", Font.BOLD, 25);
    TextField tf1 = new TextField();
    TextField tf2 = new TextField();
    JLabel label3;
    JButton bdraw =new JButton();
    JButton bunion, bintersection, bdefference, bsymmetric;

    JFrame frame1 = new JFrame("Ven Diagrams");


    // creating frame which displays input fields for sets and operation choice
    public void creatingGui() {
        frame1.setSize(400, 400);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // Calculate the center position
        int x = (screenSize.width - frame1.getWidth()) / 2;
        int y = (screenSize.height - frame1.getHeight()) / 2;

        // Set the frame's location
        frame1.setLocation(x, y);
        bdraw.setText("Draw Ven Diagram");
        tf1.setBackground(Color.PINK);
        tf2.setBackground(Color.ORANGE);


        bunion = new JButton("Union");
        bintersection = new JButton("Intersection");
        bdefference = new JButton("Difference");
        bsymmetric = new JButton("Symmetric D");



        Container c = frame1.getContentPane();
        c.setBackground(Color.ORANGE);
        JPanel panel = new JPanel();
        JLabel label1 = new JLabel();
        label1.setText("Enter Set A's values");
        JLabel label2 = new JLabel();
        label2.setText("Enter Set B's values");
        label3 = new JLabel();
        label3.setText("Enter the Operation A_B");
        label3.setPreferredSize(new Dimension(290, 30));
        panel.setBackground(new Color(173, 216, 230));
        font = new Font("Arial", Font.BOLD, 20);
        label1.setFont(font);
        label2.setFont(font);
        label3.setFont(font);

        bunion.setFont(font);
        bintersection.setFont(font);
        bdefference.setFont(font);
        bsymmetric.setFont(font);
        bunion.setPreferredSize(new Dimension(150, 40));
        bintersection.setPreferredSize(new Dimension(150, 40));
        bdefference.setPreferredSize(new Dimension(150, 40));
        bsymmetric.setPreferredSize(new Dimension(150, 40));


        tf1.setPreferredSize(new Dimension(300, 50));
        tf2.setPreferredSize(new Dimension(300, 50));
        tf1.setFont(font);
        tf2.setFont(font);

        panel.add(label1);
        panel.add(tf1);
        panel.add(label2);
        panel.add(tf2);
        panel.setVisible(true);
        bdraw.setPreferredSize(new Dimension(200, 50));
        panel.add(label3);
        panel.add(bunion);
        panel.add(bintersection);
        panel.add(bdefference);
        panel.add(bsymmetric);
        panel.add(bdraw);
        c.add(panel);

        frame1.setVisible(true);
        bdraw.addActionListener(this);
        bunion.addActionListener(this);
        bintersection.addActionListener(this);
        bdefference.addActionListener(this);
        bsymmetric.addActionListener(this);

    }

    String operation = null;

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == bunion) {
            operation = bunion.getText();
        }
        if (ae.getSource() == bintersection) {
            operation = bintersection.getText();
        }
        if (ae.getSource() == bdefference) {
            operation = bdefference.getText();
        }
        if (ae.getSource() == bsymmetric) {
            operation = bsymmetric.getText();
        }



        if (ae.getSource() == bdraw) {
            s1 = tf1.getText().split(",");
            s2 = tf2.getText().split(",");
            frame1.dispose();
            JFrame frame = new JFrame();
            frame.setSize(600, 600);
            frame.setVisible(true);
            //245, 105, 145 crison color
            frame.setBackground(new Color(57, 178, 243));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            CustomPanel panel = new CustomPanel(s1, s2, operation); // Creating the CustomPanel
            frame.add(panel); // Adding the CustomPanel to the frame
        }
    }

    public static void main(String[] args) {
        VenDiagram v1 = new VenDiagram();
        v1.creatingGui();
    }
}


class CustomPanel extends JPanel implements ActionListener {
    String operation;
    int x, y, xcord, ycord;
    int k = 0, i = 0;
    Random random = new Random();
    Set<Integer> set1 = new HashSet<Integer>();
    Set<Integer> union_set;
    Set<Integer> intersection;
    Set<Integer> difference;
    Set<Integer> set2 = new HashSet<Integer>();
    Integer s1[];
    Integer s2[];
    JButton restart;

// panel which draws circles

    public CustomPanel(String[] arr, String[] arr1, String operation) {
        this.operation = operation;
        s1 = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            s1[i] = Integer.parseInt(arr[i]);
        }

        s2 = new Integer[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            s2[i] = Integer.parseInt(arr1[i]);
        }

        set1.addAll(Arrays.asList(s1));
        set2.addAll(Arrays.asList(s2));


//performing operations using HashSet

        union_set = new HashSet<Integer>(set1);
        union_set.addAll(set2);
        intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        difference = new HashSet<>(set1);
        difference.removeAll(set2);

        restart = new JButton("RESET");
        restart.setPreferredSize(new Dimension(150,40));
        restart.addActionListener(this);

        // Set layout to BorderLayout
        setLayout(new BorderLayout());

        // Add restart button at the bottom
        add(restart, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == restart) {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            frame.dispose();
            VenDiagram v1 = new VenDiagram();
            v1.creatingGui();
        }
    }

    public void paint(Graphics g) {
        // Your paint method implementation remains unchanged

        Graphics2D g2d = (Graphics2D) g;
        int circleARadius = 150;
        int circleACenterX = 200;
        int circleACenterY = 200;
        Ellipse2D circleA = new Ellipse2D.Double(circleACenterX - circleARadius, circleACenterY - circleARadius,
                circleARadius * 2, circleARadius * 2);
        Font font = new Font("Arial", Font.PLAIN, 30);
        g2d.setFont(font);
        g2d.setColor(new Color(255, 255, 255));
        g2d.drawString("Set A ", 160, 47);
        g2d.drawString("Set B ", 350, 47);

        int circleBRadius = 150;
        int circleBCenterX = 400;
        int circleBCenterY = 200;
        Ellipse2D circleB = new Ellipse2D.Double(circleBCenterX - circleBRadius, circleBCenterY - circleBRadius,
                circleBRadius * 2, circleBRadius * 2);

        // Drawing circles and shading areas as per choosen operation by user. We use SWITCH CASE

        switch (operation) {

            //union case
            case "Union":
                for (Integer element : intersection) {
                    set1.remove(element);
                    set2.remove(element);
                }
                //drawing cirlces
                g2d.setColor(new Color(57, 240, 243));
                g2d.fill(circleA);

                g2d.setColor(new Color(57, 240, 243));
                g2d.fill(circleB);

                //drawing intersection area and coloring it
                Area areaA = new Area(circleA);
                areaA.intersect(new Area(circleB));

                g2d.setColor(new Color(179, 212, 255));
                g2d.fill(areaA);
                g2d.setColor(Color.BLACK);
                g2d.draw(circleA);
                g2d.draw(circleB);
                g2d.setColor(Color.BLACK);
                font = new Font("Arial", Font.PLAIN, 18);
                g2d.setFont(font);
                int min = 105;
                int miny = 147;

                //printing elements of set A in circle A

                for (Integer element : set1) {

                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;

                    g2d.drawString(String.valueOf(element), xcord, ycord);

                }
                min = 363;
                miny = 147;

                //printing elements of set B in circle B

                for (Integer element : set2) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;

                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 260;
                miny = 175;

                //printing common elements in intersection area
                for (Integer element : intersection) {

                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;

                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                break;


            // intersection case
            case "Intersection":
                for (Integer element : intersection) {
                    set1.remove(element);
                    set2.remove(element);
                }

                //drawing circles A, B and intersection

                g2d.setColor(Color.white);
                g2d.fill(circleA);
                g2d.fill(circleB);
                areaA = new Area(circleA);
                areaA.intersect(new Area(circleB));
                g2d.setColor(new Color(153, 218, 178));

                //painting circles

                g2d.fill(areaA);
                g2d.setColor(Color.BLACK);
                g2d.draw(circleA);
                g2d.draw(circleB);
                g2d.setColor(Color.BLACK);
                font = new Font("Arial", Font.PLAIN, 18);
                g2d.setFont(font);
                min = 105;
                miny = 147;

                //drawing elements of set A in circle A
                for (Integer element : set1) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 363;
                miny = 147;

                //drawing elements of set B in circle B
                for (Integer element : set2) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 264;
                miny = 175;
                //drawing common elements in intersection area
                for (Integer element : intersection) {

                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                break;

            //case difference operation
            case "Difference":

                for (Integer element : intersection) {
                    set1.remove(element);
                    set2.remove(element);
                }
                //drawing and painting circles
                g2d.setColor(Color.white);
                g2d.fill(circleB);
                g2d.setColor(new Color(154, 194, 219));
                g2d.fill(circleA);
                areaA = new Area(circleA);
                areaA.intersect(new Area(circleB));
                g2d.setColor(Color.WHITE);
                // g2d.fill(areaA);
                g2d.setColor(Color.BLACK);
                g2d.draw(circleA);
                g2d.draw(circleB);
                g2d.setColor(Color.BLACK);
                font = new Font("Arial", Font.PLAIN, 18);
                g2d.setFont(font);
                min = 105;
                miny = 147;
                //drawing elements of set A in circle A
                for (Integer element : set1) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 363;
                miny = 147;
                //drawing elements of set B in circle B
                for (Integer element : set2) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 264;
                miny = 175;
                //drawing common elements in intersection area
                for (Integer element : intersection) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;

                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                break;

            //case symmetric difference operation
            case "Symmetric D":
                for (Integer element : intersection) {
                    set1.remove(element);
                    set2.remove(element);
                }
                //drawing and painting circles
                g2d.setColor(new Color(57, 240, 243));
                g2d.fill(circleA);
                g2d.setColor(new Color(57, 240, 243));
                g2d.fill(circleB);
                areaA = new Area(circleA);
                areaA.intersect(new Area(circleB));
                g2d.setColor(Color.white);
                g2d.fill(areaA);
                g2d.setColor(Color.BLACK);
                g2d.draw(circleA);
                g2d.draw(circleB);
                g2d.setColor(Color.BLACK);
                font = new Font("Arial", Font.PLAIN, 18);
                g2d.setFont(font);

                min = 105;
                miny = 147;

                //drawing elements of set A in circle A
                for (Integer element : set1) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 363;
                miny = 147;
                //drawing elements of set B in circle B
                for (Integer element : set2) {
                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                min = 264;
                miny = 175;
                //drawing common elements in intersection area
                for (Integer element : intersection) {

                    xcord = min;
                    ycord = miny;
                    min += 10;
                    miny += 15;
                    g2d.drawString(String.valueOf(element), xcord, ycord);
                }
                break;
            default:
                System.out.println("invalid choice");
        }

    }
}