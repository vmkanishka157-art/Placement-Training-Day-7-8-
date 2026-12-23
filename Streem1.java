import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Streem1{
    public static void main(String[] args){
       int[] arr = {2,3,4,5,6,7};
       Arrays.stream(arr).map(n->n*n).forEach(System.out::println);

    }
}
