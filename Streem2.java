import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Streem2
{
    public static void main(String[] args)
    {
       int[] arr = {50,10,5,2,40,7};
       Arrays.stream(arr).filter(n->n >= 10).forEach(e-> System.out.println(e+" "));

    }
}
//map used to transform each element into a new value