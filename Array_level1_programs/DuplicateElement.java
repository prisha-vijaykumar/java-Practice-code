package Array_level1_programs;

import java.util.Scanner;

class DuplicateElement{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr [i]=sc.nextInt();
        }
        System.out.println("Duplicate elements:");

        for(int i=0;i<n;i++){
            boolean duplicate=false;
        
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    duplicate=true;
                    break;
                }
            }   
                if(!duplicate){
                    for(int j=i+1;j<n;j++){
                        if(arr[i]==arr[j]){
                            System.out.println(arr[i]);
                            break;
                        }
                    }
                }
        }    
        sc.close();
    }
}