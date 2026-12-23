import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Straam {
    public static void main(String[] args){
        int arr[] = IntStream.range(1,50).toArray();
        int res[] = Arrays.stream(arr).filter(n->n%2 ==0).toArray();
       System.out.println(Arrays.toString(res));
       //for odd number
       Arrays.stream(arr).filter(n->n%2 != 0).forEach(System.out::print);
    }
}