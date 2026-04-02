public class contigeous {
    public static void main(String[] args) {
        int arr[]={5,-4,-2,6,-1};
        int curren=0;
        int max=0;
        for(int i=0;i<arr.length;i++){
            curren+=arr[i];
            if(curren>max){
                max=curren;
            }
            else if(curren<0){

                curren=0;
                
            }
        }
        System.out.println("maximum sub array sum is "+max);
    }
}
