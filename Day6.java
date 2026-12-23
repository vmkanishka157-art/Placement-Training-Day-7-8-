import java.util.*;
public class Day6{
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
        for(int i = 1;i<=5;i++){
            Collections.shuffle(lst1);
            System.out.println("List after shuffle :"+lst1);
        }
       
    }
}