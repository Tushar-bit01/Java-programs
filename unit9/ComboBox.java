import javax.swing.*;
import java.awt.event.*;
public class ComboBox{
    public static void main(String args[]){
        JFrame f=new JFrame();
        JLabel l=new JLabel("Name:");
        JTextField t=new JTextField();
        String course[]={"maths","evs","computer"};
        JComboBox cb=new JComboBox(course);
        JButton b=new JButton("Submit");
        l.setBounds(10,10,30,20);
        t.setBounds(40,10,60,20);
        cb.setBounds(10,50,50,20);
        b.setBounds(60,50,50,20);

        b.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.out.println("Submit is clicked");
            }
        });
        f.add(l);
        f.add(t);
        f.add(cb);
        f.add(b);

        f.setSize(800,800);
        f.setLayout(null);
        f.setVisible(true);
    }
}