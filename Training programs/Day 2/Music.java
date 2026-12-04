public class Music {
    public static void main(String[] args) {
        int []a ={10,47,23,35};
        int []b ={56,17,42};
        int x=3;
        int y=3;
        int i=x-1;
        int j=y-1;
        int k= x+y-1;
        while(x>0 && y>0){
            while(i>=0 && j>=0){
                if(a[i]>b[j]){
                    a[k]=a[i];
                    i--;
                }
                else{
                    a[k]=b[j];
                    j--;
                }
                k--;
            }
            while(j>=0){
                a[k]=b[j];
                j--;
                k--;
            }
        System.out.println("Merged Array:");
        for(int z=0;z<a.length;z++){
            System.out.print(a[z]+" ");
        }
    }
}