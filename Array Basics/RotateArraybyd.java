import java.util.*;
public class RotateArraybyd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
            int d = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
        // code here
        n = arr.length;
       d= d%n;
        int i = 0;
        int j = d-1;
        while(i<j){
            int temp=arr[i];
            arr[i]= arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        i=d;
        j=arr.length-1;
        while(i<j){
            int temp=arr[i];
            arr[i]= arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        i=0;
        j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i]= arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
}