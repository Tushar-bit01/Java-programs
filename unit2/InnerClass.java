class Outer{
    class Inner{
        void bark(){
            System.out.println("Barrrkkk....");
        }
    }
}

class InnerClass{
    public static void main(String args[]){
        Outer o=new Outer();
        Outer.Inner i=o.new Inner();
        i.bark();
    }
}