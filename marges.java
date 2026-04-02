public class marges {
    public static void main(String[] args) {
        // nput: [1, 3, 5] and [2, 4, 6]

        int a[]={1,3,5};
        int b[]={2,4,6};
        int a_len=a.length;
        int b_len=b.length;
int c_len=a_len+b_len;
        int c[]= new int[c_len];
        for(int i=0;i<a_len;i++){
            c[i]=a[i];
        }
          for(int j=0;j<b_len;j++){
            c[a_len+j]=b[j];
        }
        for(int f:c){
System.out.print(f+"\t \t");
        }
        


        
    

    }
}
