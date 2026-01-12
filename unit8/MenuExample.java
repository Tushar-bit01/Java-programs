import java.awt.*;

public class MenuExample extends Frame{
    MenuExample(){
        MenuBar mb=new MenuBar();
        Menu m=new Menu("Account");
        MenuItem mi1=new MenuItem("login");
        MenuItem mi2=new MenuItem("signup");
        m.add(mi1);
        m.add(mi2);
        mb.add(m);
        setMenuBar(mb);

        setSize(500,500);

        setVisible(true);
    }
    public static void main(String args[]){
        new MenuExample();
    }
}