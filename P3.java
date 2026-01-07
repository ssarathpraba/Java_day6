import java.util.Scanner;
public class P3{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*JAGGED ARRAY */
        /*Array of arrays in different size-jagged array*/ 
        /*It's a combination of more than one single dimensional array*/
        int o1[]={1,2,3,4,5};
        int o2[]={1,2,3};
        int o3[]={1,2,3,4,5,6,7,8};
        int Arr[][]={o1,o2,o3};
        for(int s[]:Arr){
            for(int f:s){
                System.out.print(f+" ");
            }
            System.err.println();
        }
    }
}
