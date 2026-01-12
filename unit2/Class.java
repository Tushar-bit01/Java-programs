class Student{
    int id;
    String name;
    void display(){
        System.out.println(id+":"+name);
    }
}

class Class{
    public static void main(String args[]){
        Student s1=new Student();
        s1.id=1234;
        s1.name="Tushar";
        s1.display();
        Student s2=new Student();
        s2.id=333;
        s2.name="piyush dosti";
        s2.display();
    }
}