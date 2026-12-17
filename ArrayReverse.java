public class ArrayReverse {
    public static void main(String[]args){
        int arr[]={12,45,34,23,67,56};

        System.out.println("Original array:");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println("\nReversed array:");

        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
