import javax.swing.*;
public class SwingCheck {
public static void main(String[] args) {
    JFrame frame = new JFrame("JFrame");
    frame.setSize(300,400);
    JMenuBar mb = new JMenuBar();
    JMenu menu, submenu;
    JMenuItem i1,i2,i3,i4;
    menu = new JMenu("Menu");
    submenu = new JMenu("SubMenu");
    i1 = new JMenuItem("Item 1");
    i2 = new JMenuItem("Item 2");
    i3 = new JMenuItem("Item 3");
    i4 = new JMenuItem("Item 4");

    menu.add(i1);
    menu.add(i2);
    submenu.add(i3);
    submenu.add(i4);
    menu.add(submenu);
    mb.add(menu);
    frame.setJMenuBar(mb);
    // frame.setLayout(null); 
    // JLabel l1 = new JLabel("Click the Button");
    // l1.setBounds(100,100,100,30);
    // JButton b1 = new JButton("Button");
    // b1.setBounds(50,50,50,10);
    // frame.add(l1);
    // frame.add(b1);
    frame.setVisible(true);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}