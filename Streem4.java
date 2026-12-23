import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Streem4
{
    public static void main(String[] args)
    {
       int[] arr = {10,20,30,40,50,10};
       Arrays.stream(arr).distinct().forEach(e-> System.out.print(e+" "));

    }
}