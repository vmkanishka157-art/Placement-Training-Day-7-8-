import java.util.HashMap;
import java.util.Scanner;
public class Collections
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
// HashMap<Ke,String>
HashMap<Integer, String> stu=new HashMap<>();
stu.put(4001,"ARULNEETHI");
stu.put(4002,"AGHIL SIVASAMY");
stu.put(4004,"ASHWIN");
stu.put(4005,"BAVATHARSHINI");
stu.put(4006,"BHARATHISHANMUGAM");
System.out.println("Student Details: "+stu);
}
}