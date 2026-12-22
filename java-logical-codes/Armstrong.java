import java.util.Scanner;

public class Armstrong {
     public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int digit=0;
        int sum=0;

        int num=n;

        while(num>0){
            digit++;
            n/=10;
        }
        num=n;

        while(num>0){
            int rem=n%10;
            sum=(int)Math.pow(rem, digit);
            n/=10;
        }

        if(sum==temp)
            System.out.println("Armstrong number");
        else
            System.out.println("Not an Armstrong");
    }
    
}
