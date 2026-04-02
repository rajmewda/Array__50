public class min {
    public static void main(String[] args) {
        int arr[]={4, 2, 7, 1, 9};
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            // min=arr[i];
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("smallest value is "+min);
    }
}
