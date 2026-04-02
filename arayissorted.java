public class arayissorted {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,6};
        
        boolean issorted=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i+1]<arr[i]){
                issorted=false;
            }
        }
        if(issorted){
            System.out.println("soreted ");
        }
        else{
            System.out.println("unsorted ");
        }

        
    }
}
