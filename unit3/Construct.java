class Student{
    int id;
    Student(){
        id=101;
    }
}

class Construct{
    public static void main(String args[]){
        Student s1=new Student();
        System.out.println(s1.id);
    }
}