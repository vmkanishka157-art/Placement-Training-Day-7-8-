import java.util.ArrayList;
import java.util.*;
public class Day7
{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String[] s ={"cc","bb", "aa","dd","ee"};
ArrayList<String> lst = new ArrayList<> (Arrays.asList(s));
Collections.sort(lst);
System.out.println("List After Shuffle : "+ lst);
Collections.reverse(lst);
System.out.println("List after Sort:" + lst);
}  
}
