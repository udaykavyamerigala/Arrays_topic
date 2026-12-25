import java.util.*;
public class Threesum1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
                Set<List<Integer>> ans=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int l=j+1;l<n;l++){
                    if(arr[i]+arr[j]+arr[l]==k){
                        List<Integer> temp = Arrays.asList(arr[i], arr[j], arr[l]);
Collections.sort(temp);
ans.add(temp);
                    }
                }
            }
        }
        System.out.println(ans);
    } 
}
