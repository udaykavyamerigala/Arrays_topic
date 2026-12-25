import java.util.*;
public class fourthsum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        Arrays.sort(arr);//nlogn
        Set<List<Integer>>ans=new HashSet<>();
        for(int i=0;i<n-4;i++){
            for(int j=i+1;j<n-3;j++){
                if(i>0 && arr[i]==arr[i-1]){
                    continue;
                }
                int l=j+1;
                int r=n-1;
                while(l<r){
                    int sum=arr[i]+arr[j]+arr[l]+arr[r];
                    if(sum==k){
                        ans.add(Arrays.asList(arr[i],arr[j],arr[l],arr[r]));
                        l++;
                        r--;
                    }
                    else if(sum<k){
                        l++;
                    }
                    else{
                        r--;
                    }
                }
            }
        }
        System.out.println(ans);
    } 
}
