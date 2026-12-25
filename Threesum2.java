import java.util.*;
public class Threesum2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        Arrays.sort(arr);
        Set<List<Integer>> ans=new HashSet<>();
        for(int i=0;i<n-2;i++){
             if(i>0 && arr[i]==arr[i-1]){
             continue;
             }
             int j=i+1;
             int l=n-1;
             while(j<l){
                int sum=arr[i]+arr[j]+arr[l];
                if(sum==k){
                    ans.add(Arrays.asList(arr[i], arr[j], arr[l]));
                    j++;
                    l--;
                }
                else if(sum<k){
                    j++;
                }
                else{
                    l--;
                }
             }
        }
        System.out.println(ans);
    }
}
