// import java.util.Scanner;

// public class BinarySerch{
//     public static void main(String[] args) {
//         int []arr={10,20,40,50,60};
//         Scanner sc=new Scanner(System.in);
        
//         System.out.println("enter the number u wan to find in they array ");
//         int target=sc. nextInt();
//         int low=0;
//         int high=arr.length-1;
//        while(low<=high){
//         //find mid point 
//         int midIndex=low+(high-low)/2;
//         if(arr[midIndex]==target){
//            System.out.println("taget dounded "+arr[midIndex]);
//            break;
//         }
//         if(target <arr[midIndex]){
//             high=midIndex-1;

//         }
//          if(target >arr[midIndex]){
//             low=midIndex+1;

//         }


//        } 
       


//     }
// }
// Let’s visualize Binary Search step-by-step so it becomes very easy to understand.

// Array
// [10, 20, 40, 50, 60]
// target = 20

// Index positions:

//  0   1   2   3   4
// [10, 20, 40, 50, 60]
// 🔎 Step 1
// low = 0
// high = 4
// mid = (0 + 4) / 2 = 2

// Visualization:

//  0   1   2   3   4
// [10, 20, 40, 50, 60]
//  L       M       H
// arr[mid] = 40
// target = 20

// Since:

// 20 < 40

// We ignore the right half.

// New search area:

// [10, 20]

// Update:

// high = mid - 1 = 1
// 🔎 Step 2
// low = 0
// high = 1
// mid = (0 + 1) / 2 = 0

// Visualization:

//  0   1
// [10, 20]
//  L   H
//  M
// arr[mid] = 10
// target = 20

// Since:

// 20 > 10

// We ignore the left half.

// Update:

// low = mid + 1 = 1
// 🔎 Step 3
// low = 1
// high = 1
// mid = (1 + 1) / 2 = 1

// Visualization:

//  0   1
// [10, 20]
//      L
//      H
//      M
// arr[mid] = 20
// target = 20

// ✅ Target Found

// Index = 1