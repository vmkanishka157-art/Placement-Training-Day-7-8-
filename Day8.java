import java.util.*;
public class Day8
{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
ArrayList<String> lst = new ArrayList<> ();
lst.add("AA");
lst.add("BB");
lst.add("cc");
lst.add("DD");
String[] arr = new String[lst.size()];
lst.toArray(arr);
String[] s ={"CC","BB", "CC","DD","EE"};
for(String a:arr)
    System.out.println("Name : " +a);
}  
}

