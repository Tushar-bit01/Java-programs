class Student{
    int id;
    //constructor overloading jvm willd ecide which one to call
    Student(int id){
        this.id=id;
    }
    Student(){
        id=400;
    }
}

class ParaConstruct{
    public static void main(String args[]){
        Student s1=new Student(24);
        Student s2=new Student();
        System.out.println(s1.id);
        System.out.println(s2.id);
    }
}