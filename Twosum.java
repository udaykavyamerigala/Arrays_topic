//arr[]={2,6,5,8,11} target=14
import java.util.*;
public class Twosum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int c=k-arr[i];
            if(map.containsKey(c)){
                System.out.println(map.get(c) + " " + i);
            }
            map.put(arr[i], i);
        }
    }
}