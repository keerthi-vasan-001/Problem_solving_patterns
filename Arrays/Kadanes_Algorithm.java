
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
       int sum=0;
       int maxi=Integer.MIN_VALUE;
       for(int i=0;i<arr.length;i++)
       {
           sum+=arr[i];
           if(sum>maxi) maxi=sum;
           if(sum<0) sum=0;
       }
       System.out.println("MAX :"+maxi);
      
    }
}
