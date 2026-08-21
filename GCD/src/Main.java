import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        while(n1 != n2){
            if(n1>n2){
                n1 = n1 - n2;
            } else {
                n2 = n2 - n1;
            }

        }
        System.out.println("Greatest Common Divisor: " + n2);

    }
}