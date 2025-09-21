public class MAXIMUM_VALUE {
    public static void main(String[] args) {
        int[] arr={10,20,100,30,40,50,60};
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("MAXIMUM ELEMENT IN AN ARRAY : "+ max);
    }
}
