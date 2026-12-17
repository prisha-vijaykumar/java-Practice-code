public class ArraySmallest {
    public static void main(String[]args){
        int arr[]={12,45,34,67,23};
        int smallest = arr[0];

        for(int i=1;i<arr.length;i++){
            if(arr[i]<smallest){
                smallest = arr[i];
            }
            
        }
        System.out.println("Smallest="+smallest);

    }
    
}
