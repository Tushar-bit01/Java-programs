class Animal{
    void sound(){
        System.out.println("They will make some sound");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("Bark..");
    }
}

class MethodOverriding{
    public static void main (String args[]){
        Animal a=new Dog();
        a.sound();
        a=new Animal();
        a.sound();

    }
}