import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Streem3
{
    public static void main(String[] args)
    {
       int[] arr = {50,10,5,-2,40,-7};
       Arrays.stream(arr).map(n->Math.abs(n)).forEach(e-> System.out.println(e+" "));

    }
}