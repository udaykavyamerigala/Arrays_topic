import java.util.*;
public class Trapping_Rainwater {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int right=n-1;
        int left_max=0;
        int right_max=0;
        int max=0;
        while(left<right){
            if(arr[left]<arr[right]){
                if(arr[left]>=left_max){
                    left_max=arr[left];
                }
                else{
                    max+=left_max-arr[left];
                }
                left++;
            }
            else{
                if(arr[right]>=right_max){
                    right_max=arr[right];
                }
                else{
                    max+=right_max-arr[right];
                }
                right--;
            }
        }
        System.out.println(max);
    }
}
