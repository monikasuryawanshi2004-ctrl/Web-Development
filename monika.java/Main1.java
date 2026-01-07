
//15.
public class Main1 {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
    
        int i = 0;
        for(int j = 1; j < arr.length; j++){
            int maximum = arr[i]*arr[j]; 
        }
        System.out.println("The Maximum Array is"+maximum);
    }
}