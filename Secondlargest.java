public class Secondlargest {
    public static void main(String[] args) {
        // int arr[]={12, 35, 1, 10, 34, 1};
        int arr[]={12, 13, 11, 15, 14};
        for(int i=0;i<arr.length;i++){
            int temp;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
      System.out.println("second smallest  number is "+arr[0]);
        }
    }


