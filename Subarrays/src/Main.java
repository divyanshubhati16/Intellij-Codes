public class Main {

    public static void maxSubarraySum(int numbers[]){
        int maxsum = Integer.MIN_VALUE;
        int currsum=0;
        for(int i=0;i<numbers.length;i++){
            for(int j=0;j<numbers.length;j++){
                 currsum=0;
                for(int k=i;k<=j;k++)
                {
                    currsum += numbers[k];
                }
                System.out.println(currsum);
                if(currsum>maxsum){
                    maxsum = currsum;
                   }
            }
            //System.out.println();
        }
        System.out.println("Max Sum is: "+maxsum);
    }
    /* public static void printSubarrays(int numbers[]){
        // int count=0;
        for(int i=0;i<numbers.length;i++)
        {
            for(int j=0;j<numbers.length;j++)
            {
                for(int k=i;k<=j;k++)
                {
                    System.out.print(numbers[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
        //System.out.println("total subarrays are: "+ count);
    }*/
    public static void main(String[] args) {

        int numbers[] = {2, 4, 6, 8, 10};
        //printSubarrays(numbers);
        maxSubarraySum(numbers);

    }
}