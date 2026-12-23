import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Straam1 {
    public static void main(String[] args){
        int arr[] = IntStream.range(1,50).toArray();
       System.out.println(Arrays.toString(arr));
    }
}
