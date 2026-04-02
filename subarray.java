public class subarray{
    public static void main(String[] args) {
        int arr[]={-5,4,6,-3,4,-1};
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];



                if(sum>maxsum){
                    maxsum=sum;
                }
            }
        }
        System.out.println("maximum subarray is"+maxsum);
    }
}