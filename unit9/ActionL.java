import javax.swing.*;
import java.awt.event.*;

public class ActionL{
    public static void main(String args[]){
        JFrame f=new JFrame();
        JLabel l=new JLabel("Name:");
        JTextField t=new JTextField();
        JButton b=new JButton("Submit");

        b.setBounds(50,50,100,30);

        b.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.out.println("action performed");
            }
        });
        f.add(l);
        f.add(b);
        f.add(t);

        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);
    }
}