import java.util.Scanner;

public class Main {

    /* public static void binToDec(int binNum){
       // int myNum= binNum;
        int decNum = 0;
        int pow = 0;

        while(binNum > 0){
            int last_digit = binNum % 10;
            decNum = decNum + (last_digit * (int)Math.pow(2,pow));

            pow++;
            binNum = binNum/10;
        }
        System.out.println(decNum);

    } */

    public static void decToBin(int n){
        int binNum = 0;
        int pow = 0;

        while(n > 0){
            int rem = n % 2;
            binNum = binNum + (rem * (int)Math.pow(10, pow));

            pow++;
            n = n / 2;
        }
        System.out.println(binNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //binToDec(n);
         decToBin(n);

    }
}