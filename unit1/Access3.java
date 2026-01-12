class Test{
    private int a=10;
    public void show(){
        System.out.println(a);
    }
}
class Access3{
    public static void main(String args[]){
        Test t=new Test();
        t.show();
    }
}