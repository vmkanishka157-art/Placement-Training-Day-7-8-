import java.util.*;
public class Day4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lst = new ArrayList<>();
        System.out.println("Enter no :");
        int n = sc.nextInt();
        for(int i =0;i<n;i++){
            System.out.println("Enter Elements " +i+":");
            lst.add(sc.nextInt());
        }
        ArrayList<String> lst1 = new ArrayList<>();
        System.out.println("Enter no :");
        int m = sc.nextInt();
        for(int i =0;i<n;i++){
            System.out.println("Enter Elements " +i+":");
            lst1.add(sc.next());
        }
        List obj = new ArrayList();
        obj.add(lst);
        obj.add(lst1);
        for(Object o:obj)
            System.out.println(o.toString());
    }
}// to store multiple datatype into an Arraylist  
// In Integer we give any word means it returns error in string we give it takes automatically string