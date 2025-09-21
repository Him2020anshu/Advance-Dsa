public class prefix {
    public static void main(String[] args) {
        int [] arr={6,4,5,-3,2,8};
        int n= arr.length;
        int[] res= new int[n];
        res[0]=arr[0];
        for(int i=1;i<n;i++){
            res[i]=res[i-1]+arr[i];
        }
        for(int num:res){
            System.out.print(num +" ");
        }
    }
}
