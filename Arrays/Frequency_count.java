
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String line=sc.nextLine().trim();
        line=line.replaceAll("\\[|\\]","");
        String parts[]=line.split(",");
        int [] arr= new int[parts.length];
        for(int i=0;i<parts.length;i++)
        {
            arr[i]=Integer.parseInt(parts[i].trim());
        }
        // Actual code starts here
     Map<Integer,Integer>mp=new LinkedHashMap<>();
     for(int i:arr)
     {
         mp.put(i,mp.getOrDefault(i,0)+1);
     }
     for(Map.Entry<Integer,Integer>i:mp.entrySet())
     {
         System.out.println(i.getKey() +": "+i.getValue());
     }
      
    }
}
