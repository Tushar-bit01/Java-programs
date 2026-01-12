class InvalidExc extends Exception{
    InvalidExc(String msg){
        super(msg);
    }
}
class CustomException{
    static void ageCheck(int age) throws InvalidExc{
        if(age<10){
            throw new InvalidExc("Inavlid age");
        }
    }
    public static void main(String args[]){
        try{
            ageCheck(5);
        }catch(InvalidExc e){
            System.out.println(e.getMessage());
        }
    }
}