import java.util.Scanner;

public class GCDLCM {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();
        int b=sc.nextInt();

        int x=Math.abs(a);
        int y=Math.abs(b);
        int num1=x,num2=y;

        while(y!=0){
            int rem=x%y;
            x=y;
            y=rem;
        }
        int gcd=x;
        int lcm=(gcd==0) ? 0:(num1/gcd)*num2;

        System.out.println("GCD: "+gcd);
        System.out.println("LCM: "+lcm);
    } 
}
