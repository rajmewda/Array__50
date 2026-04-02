import java.util.Scanner;

public class Binary{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of arry");
int size=sc.nextInt();
int arr[]=new int[size];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();

}
System.out.println("enter the element u want to find in theee array");
int target=sc.nextInt();

findnumber(arr, target);
        
    }
    public static void findnumber(int []arr,int target){
            int li=0;
            
            int hi=arr.length-1;
            while (li<=hi) {
                int mid=li+(li+hi)/2;
                if(arr[mid]==target){
                    System.out.println("element is founded  at "+mid +":"+arr[mid]);
                    break;
                }
                if(target>arr[mid]){
                    li=mid+1;
                }
                else{
                    hi=mid-1;
                }
                
            }
    }
}