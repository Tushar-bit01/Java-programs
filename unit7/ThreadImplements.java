class MyRunnable implements Runnable{
    public void run(){
        System.out.println("Thread is running.......");
    }
}

class ThreadImplements{
    public static void main(String args[]){
        MyRunnable r=new MyRunnable();
        Thread t=new Thread(r);
        t.start();
    }
}