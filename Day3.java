import java.util.*;
public class Day3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lst = new ArrayList<>();
        System.out.println("Enter no :");
        int n = sc.nextInt();
        for(int i =0;i<n;i++){
            System.out.println("Enter Elements " +i+":");
            lst.add(sc.nextInt());
        }
        for(Object o:lst)
            System.out.println(o.toString());
    }
}
