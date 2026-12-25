import java.util.*;
public class squaresofsorted1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int temp[]=new int[n];
       int k=n-1;
       int j=n-1;
       for(int i=0;i<n;i++){
        while(i<=j){
            if(arr[i]*arr[i]<arr[j]*arr[j]){
                temp[k]=arr[j]*arr[j];
                k--;
                j--;
            }
            else{
                temp[k]=arr[i]*arr[i];
                k--;
                i++;
            }
         }

        
        }
        System.out.print(Arrays.toString(temp));
    }
}
