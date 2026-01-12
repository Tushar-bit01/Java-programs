class Parent{
    void show(){
        System.out.println("hellow");
    }
}
class Child extends Parent{

}

class Inheritance{
    public static void main(String args[]){
        Child c=new Child();
        c.show();
    }
}