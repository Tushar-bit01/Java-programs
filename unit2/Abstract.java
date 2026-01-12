abstract class Shape{//we cant create object from this class because its abstract
    abstract void Draw();//abstract method no body
}

class Circle extends Shape{
    void Draw(){
        System.out.println("Draw circle");//since Shape class has abstarct method this Draw will override it 
    }
}

class Abstract{
    public static void main(String args[]){
        Shape d=new Circle();
        d.Draw();
    }
}