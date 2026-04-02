public class leftrotateby {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
    //     for(int i=0;i<arr.length/2;i++){
    //         int temp=arr[i];
    //    arr[i]= arr[arr.length-i-1]
    //    ;
    //    arr[arr.length-i-1]=temp;
    

        
    //     }
    //     for(int j:arr){
    //         System.out.println(j);
    //     }
    int tem=arr[0];
    for(int i=0;i<arr.length-1;i++){
        arr[i]=arr[i+1];

        
    }
    arr[arr.length-1]=tem;
    for(int k:arr){
        System.out.println(k);
    }
}

}
