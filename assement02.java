
import java.util.Scanner;

public class assement02 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int arr[]={10,20,30,40,50,60,70,20};
        System.out.print("ENTER THE SEARCHES ELEMENT :");
        int target= sc.nextInt();
        int flag=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("ELEMENT FOUND AT INDEX "+ i);
                flag=1;
                //if you want to return only first occurance than we will use break command
                //Break;
            }
        }
        if(flag==0){
            System.out.println("element not found");
        }
    }

}
