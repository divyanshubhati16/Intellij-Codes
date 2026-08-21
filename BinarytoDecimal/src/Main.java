//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    /*public static void  binToDec(int binNum){
        int myNum = binNum;
        int power = 0;
        int decNum = 0;

        while(binNum > 0){
            int last_digit = binNum % 10;
            decNum = decNum + (last_digit * (int)Math.pow(2, power));

            power++;
            binNum = binNum/10;
        }

        System.out.println("binary to decimal of " + myNum + " is: " +decNum);

    } */

    public static void decToBin(int n){
        int decNum = n;
        int pow = 0;
        int binNum = 0;

        while(n > 0){
            int rem = n % 2;
            binNum = binNum + (rem * (int)Math.pow(10,pow));

            pow++;
            n = n / 2;
        }

       System.out.println("decimal to binary of " + decNum + " is "+ binNum);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //binToDec(n);
        decToBin(n);
    }
}