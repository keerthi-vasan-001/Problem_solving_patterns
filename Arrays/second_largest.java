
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
        int maxi=arr[0];
        int second_maxi=Integer.MIN_VALUE;
        for(int i:arr)
        {
           if(i>maxi)
           {
               second_maxi=maxi;
               maxi=i;
           }
           if(i>second_maxi&&i!=maxi)
           {
               second_maxi=i;
           }
        }
        if(second_maxi==Integer.MIN_VALUE)
        {
            System.out.print("NO 2 nd largest value");
        }
        else{
        System.out.println("Maxi :"+maxi+" 2 nd maxi:"+second_maxi);
        }
      
    }
}
