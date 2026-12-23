import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums)
        {
            map.put(n,map.getOrDefault(n,0)+1);
                    }
        List<Integer> lst=new ArrayList<>(map.keySet());
        lst.sort((a,b)->map.get(b)-map.get(a));
        int res[]=new int[k];
        for(int i=0;i<k;i++)
           res[i]=lst.get(i);
        return res;
    }
}
class Main
{
public static void main(String args[])
{
int nums[] = {1,1,1,2,2,3};
Solution s=new Solution();
int res[]=s.topKFrequent(nums,2);
for(int r:res)
System.out.print(r + " ");
}}