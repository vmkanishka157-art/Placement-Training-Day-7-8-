class Emp {
   void display(){
    System.out.println("From method");
   } 
}
public class Oops{
    public static void main(String[] args){
        Emp e = new Emp(); // new operator keyword creat an instance class
        e.display();
    }
}