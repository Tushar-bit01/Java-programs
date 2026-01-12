class A extends Thread{
    public void run(){
        System.out.println("A thread is running");
    }
}

class B extends Thread{
    public void run(){
        System.out.println("B thread is running");
    }
}

class MutipleEt{
    public static void main(String args[]){
        A t1=new A();
        B t2=new B();

        t1.start();
        t2.start();
    }
}