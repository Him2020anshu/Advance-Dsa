public class squareRoot {
    public static void main(String[] args){
        int target = 9;
        int si = 1;
        int ei = target;
       // int ans = -1;  // Variable to store the answer

        while(si <= ei){
            int mid = (si + ei) / 2;
            int sqr = mid * mid;

            if(sqr == target){
                System.out.println("SQUARE ROOT OF NUMBER IS " + mid);
                return;  // Exit after finding exact square root
            }
            if(sqr < target){
                si = mid + 1;
                //ans = mid;  // Update answer as mid if sqr < target
            } else {
                ei = mid - 1;
            }
        }

       // System.out.println("SQUARE ROOT OF NUMBER IS " + ans);
    }
}

