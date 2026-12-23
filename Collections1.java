import java.util.HashMap;
import java.util.Scanner;
public class Collections1
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
// HashMap<Ke,String>
HashMap<Integer, String> stu=new HashMap<>();
stu.put(4001,"kanishka");
stu.put(4002,"divya");
stu.put(4004,"bhavana");
stu.put(4005,"bava");
stu.put(4006,"dhanushree");
System.out.println("Student Details: "+stu);
System.out.println("Student keys :"+stu.keySet());
System.out.println("Student values :"+stu.values());
System.out.println("contains reg no :"+stu.containsKey(4004));
}
}