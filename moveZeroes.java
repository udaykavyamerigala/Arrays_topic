import java.util.*;
public class moveZeroes {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int temp[]=new int[n];
    int k=0;
    for(int i=0;i<n;i++){
        if(arr[i]!=0){
            temp[k]=arr[i];
            k++;
        }
    }
    for(int i=k;i<n;i++){
        temp[i]=0;
    }
    System.out.print(Arrays.toString(temp));
   } 
}
