public class margeTwoa {
    public static void main(String[] args) {
        int a[]={1,2,3,0,0,0};
        int b[]={2,5,6};
       int m=3;
       int n=3;
        int i=m-1;
        int j=n-1;
        int index=n+m-1;
        while (j>=0&& i>=0) {
            if(a[i]>=b[j]){
                a[index--]=a[i--];
              

            }else{
                a[index--]=b[j--];
                
            }
            
        }
        while (j>=0) {
            a[index--]=b[j--];
            
        }
        for(int k:a){
            System.out.println(k);
        }
    }
}
