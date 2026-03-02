
import java.util.*;
class Max_min{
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
        int mini=arr[0];
        for(int i:arr)
        {
            if(i>maxi) maxi=i;
            if(i<mini) mini=i;
        }
        System.out.println("Maxi :"+maxi+" Mini:"+mini);
      
    }
}
