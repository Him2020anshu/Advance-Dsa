import java.util.Scanner;
public class basic_of_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter the size of an array :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("ENTER THE "+(i+1)+" ELEMENT : ");
            arr[i]=sc.nextInt();
        } 
        // for printing element of an array
        for(int item  : arr){
            System.out.print(item + " ");
        }
    }
    
}
