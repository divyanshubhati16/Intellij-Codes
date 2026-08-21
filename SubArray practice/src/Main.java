import java.util.*;
import java.util.Scanner;

public class Main {

    /*public static void printSubArrays(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
        System.out.println();

    } */

public static void maxSubArraySum(int arr[]){
    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr.length;j++){
            currSum = 0;
            for(int k=i;k<=j;k++){
                currSum += arr[k];
            }
            System.out.println(currSum);
            if(currSum > maxSum){
                maxSum = currSum;
            }
        }
    }
    System.out.print("Max sum of SubArrays is: "+ maxSum);
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        //printSubArrays(arr);
        maxSubArraySum(arr);

    }
}