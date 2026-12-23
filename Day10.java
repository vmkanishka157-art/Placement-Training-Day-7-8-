import java.util.*;
public class Day10 {
    public static void main(String[] args){
      
        LinkedHashSet<String> stu = new LinkedHashSet<>();
        stu.add("KANI");
        stu.add("HANI");
        stu.add("DIVYA");
        stu.add("SABI");
        stu.add("BHAVANA");
        System.out.println("All List :"+stu);
        stu.addFirst("BAVA");
        stu.addLast("VENUS");
        System.out.println("All List :"+stu);

    }
}