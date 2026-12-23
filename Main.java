class Emp{
    int eno,sal;
    String ename;
    void input(int e ,int s,String na){
        eno = e;
        sal = s;
        ename = na;
    }
    void display(){
        System.out.println("Emp no : "+eno);
        System.out.println("Emp sal : "+sal);
        System.out.println("Emp name : "+ename);
    }
}
public class Main {
    public static void main(String[] args)
    {
        Emp  e = new Emp();
        e.input(4002,20000000,"KANISHKA");
        e.display(); 
    }
}
