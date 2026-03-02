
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
        int [] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<=arr.length-1;i++)
        {
            prefix[i]=prefix[i-1]+arr[i];
        }
        System.out.println("The Prefix sum array :"+Arrays.toString(prefix));
      
    }
}
