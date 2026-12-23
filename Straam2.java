import java.util.*;
import java.util.stream.IntStream;//java,util,stream -packages,IntStream -predefined class
public class Straam2 {
    public static void main(String[] args){
       
       System.out.println("Sum is : " + Arrays.stream(IntStream.range(1,10).toArray()).sum());
        System.out.println("max is : " + Arrays.stream(IntStream.range(1,10).toArray()).max().getAsInt());

    }
}