class Task implements Runnable{
    public void run(){
        System.out.println(Thread.currentThread().getName());
    }
}

class MultipleIT{
    public static void main(String args[]){
        Task r=new Task();
        Thread t1=new Thread(r);
        Thread t2=new Thread(r);

        t1.start();
        t2.start();
    }
}