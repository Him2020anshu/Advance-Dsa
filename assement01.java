
import java.util.Scanner;

public class assement01 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE SIZE OF AN ARRAY :");
        int n= sc.nextInt();
        int marks[]=new int [n];
        for(int i=0;i<marks.length;i++){
            System.out.print("ENTER THE "+(i+1)+" ELEMENT : ");
            marks[i]=sc.nextInt();
        }
        for(int i=0;i<marks.length;i++){
            if(marks[i]<35){
                System.out.println("ROLL NUMBER OF STUDENT IS " + (i+1));
            }
        }
    }
}
