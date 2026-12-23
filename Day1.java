import java.util.*;
public class Day1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList lst = new ArrayList();
        System.out.println("Enter no :");
        int n = sc.nextInt();
        for(int i =0;i<n;i++){
            System.out.println("Enter Elements " +i+":");
            lst.add(sc.next());
        }
        for(Object o:lst)
            System.out.println(o.toString());
    }
}