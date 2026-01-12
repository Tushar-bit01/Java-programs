class WrapperClass{
    public static void main(String args[]){
        int a=10;//Primitive data type
        Integer obj=a;//Autoboxing Java converts int → Integer object automatically
        int b=obj;//Unboxing Java converts object → primitive
        System.out.println(obj);
        System.out.println(b);
    }
}