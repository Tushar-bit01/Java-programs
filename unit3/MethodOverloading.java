class Sum{
    int Sum(int a,int b){
        return a+b;
    }
    int Sum(int a,int b,int c){
        return a+b+c;
    }
}

class MethodOverloading{
    public static void main(String args[]){
        Sum s1=new Sum();
        System.out.println(s1.Sum(2,3));
        System.out.println(s1.Sum(4,5,6));
    }
}