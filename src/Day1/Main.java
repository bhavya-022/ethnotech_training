package Day1;
/*import java.util.Arrays;

public class Main {

    public static int[] runningSum(int[] nums) {

        for(int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + nums[i];
        }

        return nums;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4};

        int[] result = runningSum(nums);

        System.out.println(Arrays.toString(result));
    }
}*/
public class Main {
    public static void main(String[] args) {
       /* int rev=0;
        //int number=originalnumber;
        int originalnumber=34562;
        int n=originalnumber;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        System.out.println(n);
        System.out.print(rev);
        if(originalnumber==rev) {
            System.out.print("palindrome");
        }
            else{
                System.out.print("not a palindrome");

            }*/
        /*int n=5;
        int fact=1;
        for(n=5;n>=1;n--){
            fact=n*fact;
        }
        System.out.print(fact);*/
        /*int start=1;
        int sum=0;
        int n=10;
        while(n>0){
            System.out.println(start);
            sum=sum+start;
            start=start+4;
            //n--;
            //sum=sum+start;
            n--;
        }
        System.out.print(sum);*/
        /*long num=3451124516L;
        //int num=(int)n;
        int x=1;
        int count=0;
        while(num>0)
        {
            long digit=num%10;
            if(digit==x)
            {
                count++;
            }
            num=num/10;
            //System.out.print(count);

        }
        System.out.print(count);*/
        /*for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }*/
        /*int n=6;
        for(int i=1;i<=n;i++){
            int spaces=n-i;
            for(int sp=1;sp<=spaces;sp++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }*/
        /*int n=5;
        for(int row=1;row<=n;row++){
            int howmanyspaces=n-row;
            for(int space =1;space<=howmanyspaces;space++){
                System.out.print(" ");
            }
            for(int col=1;col<=2*row-1;col++){
                System.out.print(col);
            }
            System.out.println();*/
        /*int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();*/
        int n=5;
        for(int i=1;i<=5;i++){
            for(int s=1;s<=n-1;s++){
                System.out.print("  ");
            }
            for(int j=1;j<=n-i+1;j++){
                System.out.print(""+j);
            }
            System.out.println();

        }


    }
}