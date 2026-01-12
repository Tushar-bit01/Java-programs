import javax.swing.*;

class SwingExample{
    public static void main(String args[]){
        JFrame f=new JFrame();
        JLabel l=new JLabel("Name:");
        JTextField t=new JTextField();
        JButton b=new JButton("Submit");
        l.setBounds(20,20,80,25);
        t.setBounds(100,20,120,25);
        b.setBounds(100,60,100,30);

        f.add(l);
        f.add(t);
        f.add(b);

        f.setSize(300,150);
        f.setLayout(null);
        f.setVisible(true);

    }
}