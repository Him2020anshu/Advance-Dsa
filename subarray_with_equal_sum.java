// public class subarray_with_equal_sum {
//     public static void main(String[] args) {
//         int [] arr={3,4,-2,5,8,20,-10,8};
//         int n=arr.length;
//         for(int i=0;i<n-1;i++){
//             int sum1=0,sum2=0;
//             for(int j=0;j<=1;j++){
//                 sum1+=arr[i];
//             }
//             for(int j=i+1;j<n;j++){
//                 sum2+=arr[i];
//             }
//             if(sum1==sum2){
//                 System.out.println("sunarray found");
//                 return;
//             }
//         }
//         System.out.println("sunarray not found");
//     }
// }
//time complexity of above code is o(n^2)

//there is different method also to do same question
public class subarray_with_equal_sum {
    public static void main(String[] args) {
        int arr[]={3,4,-2,5,8,20,-10,8};
        int n=arr.length;
        int totalSum=0;
        for(int num:arr){
            totalSum+=num;
        }
        int prefix=0;
        for(int i=0;i<n-1;i++){
            prefix+=arr[i];
            int ans=totalSum-prefix;
            if(ans==prefix){
                System.out.println("SUBARRAY FOUND");
                return;
            }
        }
        System.out.println("SUBARRAY NOT FOUND");
    }
}    