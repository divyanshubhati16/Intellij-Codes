//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);

////////////////  Pattern 1 ///////////////// Half Pyramid /////////////////
       /* int n = sc.nextInt();             *
        for(int i=1;i<=n;i++){              **
            for(int j=1;j<=i;j++){          ***
                System.out.print("*");      ****
            }                               *****
            System.out.println();
       */

        /// /////////////////   Pattern 2 ///////////////// Hollow Rectangle ////////////////////
    /*    int n = 4;
        int m = 5;                                          // *****
        for (int i = 1; i <= n; i++) {                      // *   *
            for (int j = 1; j <= m; j++) {                  // *   *
                if (i == 1 || j == 1 || i == n || j == m) { // *****
                    System.out.print("*");
                } else System.out.print(" ");
            }
            System.out.println();
        } */

import java.util.Scanner;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       /* for(int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        } */

       /* for(int i=1;i<=n;i++){
            for(int j=1;j<=(n-i+1);j++){
                System.out.print(j+" ");
            }
            System.out.println();
        } */

        /*for(int i=1;i<=n;i++){
            for(int j=1; j<=i;j++){
                int sum = i+j;
                if(sum % 2 == 0){
                    System.out.print("1");
                } else{
                    System.out.print("0");
                }
            }
            System.out.println();
        } */
        /// /////////////////////////// Butterfly Pattern //////////////////////////
       /* for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            int spaces = 2*(n-i);
            for(int j=1;j<=spaces;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            int spaces = 2*(n-i);
            for(int j=1;j<=spaces;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }  */

        for(int i=1;i<=n;i++){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i-1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
         //lower half
        for(int i=n;i>=1;i--){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i-1);j++){
                System.out.print("*");
            }
            System.out.println();
        }

















    }
}



















