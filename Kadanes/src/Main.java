public class Main {

    public static void kadanes(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0;i<numbers.length;i++){
            currSum += numbers[i];
            if(currSum < 0){
                currSum=0;
            }
            if(maxSum < currSum){
                maxSum = currSum;
            }
        }
        System.out.println("Max sum of subarray is: "+maxSum);

    }
    public static void main(String[] args) {
        int numbers[] = {-2,-3,4,-1,-2,1,5,-3};
        kadanes(numbers);
        }
}