interface Animal{
    abstract void sound();
}

class Dog implements Animal{
    public void sound(){
        System.out.println("Bark");
    }
}

class Interface{
    public static void main(String args[]){
        Animal a1=new Dog();
        a1.sound();
    }
}