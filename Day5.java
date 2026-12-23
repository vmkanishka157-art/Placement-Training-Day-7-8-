import java.util.*;
public class Day5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter no :");
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<String> lst1 = new ArrayList<>();
        for(int i =0;i<n;i++){
            System.out.println("Enter Elements " +i+":");
            lst1.add(sc.nextLine());
        }
        System.out.println("Student List :"+lst1);
        System.out.println("Enter name to remove : ");
        lst1.remove(sc.nextLine());
        System.out.println("List after removed students :"+lst1);
        Collections.sort(lst1);
        System.out.println("List after sorted students :"+lst1);
        Collections.reverse(lst1);
        System.out.println("List after reversed students :"+lst1);
        System.out.println("Total students :"+lst1.size());
        System.out.println("Enter index to get student :");
        int idx = sc.nextInt();
        System.out.println("Searched student :"+lst1.get(idx));
    }
}