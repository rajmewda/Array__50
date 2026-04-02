import java.util.Scanner;

public class Evenodd {

     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         
         System.out.println("enter the size of array");
         int size=sc.nextInt();
         int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        for(int k:arr){
            if( k %2==0){
                
                System.out.print("even :"+k+"\t");
            }
            else{
                System.out.print("odd : "+k+"\t");
            }

// System.out.println();
        }
System.out.println();

     }
}