import java.awt.*;

public class AwtGUI extends Frame{
    AwtGUI(){
        setLayout(new FlowLayout());
        add(new Button("one"));
        add(new Button("two"));
        setSize(200,200);
        setVisible(true);
    }
    public static void main(String args[]){
        new AwtGUI();
    }
}