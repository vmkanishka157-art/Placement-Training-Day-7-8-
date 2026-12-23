import java.util.*;
public class Day9 {
    public static void main(String[] args){
      
        LinkedList<String> stu = new LinkedList<>();
        stu.add("kani");
        stu.add("hani");
        stu.add("divya");
        stu.add("sabi");
        stu.add("bavana");
        System.out.println("All List :"+stu);
        stu.addFirst("divya");
        stu.addLast("venus");
        System.out.println("All List :"+stu);

    }
}