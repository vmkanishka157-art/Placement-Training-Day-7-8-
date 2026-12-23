import java.util.*;
public class Day3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String[] s = {"CC","BB","AA","DD","EE"};
        ArrayList<String> lst = new ArrayList<>(Arrays.asList(s));
        Collections.sort(lst);
        System.out.println("List after shuffle :"+lst);
        Collections.reverse(lst);
            System.out.println(List after sort :+lst);
    }
}
