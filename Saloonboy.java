import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Saloonboy extends JFrame implements ActionListener, MouseListener
{
    private JPanel panel;
    private JLabel label1, label2, label3, label4, label5;
    private JTextField tf;
    private JPasswordField pf;
    private JRadioButton rb1, rb2;
    private ButtonGroup bg;
    private JButton bt, bt1;
    private JComboBox combo;
    private JTextArea ta;
    private Color c1, c2, c3;
    private Font f1;

    public Saloonboy()
    {
        super("Saloon Management System");
        super.setBounds(600,350,800,400);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);

        // Background color of panel → PINK
        c1 = new Color(255,192,203);
        panel.setBackground(c1);

        // Title Label
        label1 = new JLabel("Nyme Makeover");
        label1.setBounds(300,0,250,50);
        c2 = new Color(255,0,0); // RED
        label1.setForeground(c2);
        f1 = new Font("Cambria", Font.BOLD, 30);
        label1.setFont(f1);
        label1.addMouseListener(this);
        panel.add(label1);

        // Name Label & TextField
        label2 = new JLabel("Your Name");
        label2.setBounds(20,30,80,20);
        c3 = new Color(255,165,0); // ORANGE
        label2.setBackground(c3);
        label2.setOpaque(true);
        panel.add(label2);

        tf = new JTextField();
        tf.setBounds(120,30,120,20);
        panel.add(tf);

        // Password Label & Field
        label3 = new JLabel("Password");
        label3.setBounds(20,60,100,20);
        panel.add(label3);

        pf = new JPasswordField();
        pf.setBounds(120,60,120,20);
        pf.setEchoChar('*');
        panel.add(pf);

        // Gender Radio Buttons
        label4 = new JLabel("Gender");
        label4.setBounds(20,90,100,20);
        panel.add(label4);

        rb1 = new JRadioButton("Male");
        rb1.setBounds(120,90,100,20);
        panel.add(rb1);

        rb2 = new JRadioButton("Female");
        rb2.setBounds(240,90,100,20);
        panel.add(rb2);

        bg = new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);

        // Services Label & ComboBox
        label5 = new JLabel("Our Services");
        label5.setBounds(20,150,120,20);
        label5.setForeground(c2);
        label5.addMouseListener(this);
        panel.add(label5);

        String items[] = {"","Hair Cut","Hair Spa","Body Spa","Pedicure","Hair Wash","Facial"};
        combo = new JComboBox(items);
        combo.setBounds(140,150,120,20);
        combo.setForeground(c2);
        panel.add(combo);

        // Text Area for Details
        ta = new JTextArea();
        ta.setBounds(300,180,350,100);
        panel.add(ta);

        // Buttons
        bt = new JButton("Save");
        bt.setBounds(350,300,100,25);
        bt.addMouseListener(this);
        panel.add(bt);

        bt1 = new JButton("Close");
        bt1.setBounds(470,300,100,25);
        bt1.addActionListener(this);
        panel.add(bt1);

        super.add(panel);
    }

    // ActionListener
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == bt1)
        {
            System.exit(0);
        }
    }

    // MouseListener
    public void mouseClicked(MouseEvent me)
    {
        if(me.getSource() == label1)
        {
            label1.setText("Nyme Saloon");
        }
    }

    public void mousePressed(MouseEvent me)
    {
        if(me.getSource() == label5)
        {
            label5.setText("Our Facilities");
        }
    }

    public void mouseReleased(MouseEvent me)
    {
        if(me.getSource() == label5)
        {
            label5.setText("Our Services");
        }
    }

    public void mouseEntered(MouseEvent me)
    {
        if(me.getSource() == bt)
        {
            bt.setBackground(Color.RED);
        }
    }

    public void mouseExited(MouseEvent me)
    {
        if(me.getSource() == bt)
        {
            bt.setBackground(Color.ORANGE);
        }
    }
}
