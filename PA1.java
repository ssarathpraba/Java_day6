import java.util.Scanner;
public class PA1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];int a;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int j=n-1;j>=0;j--){
            if(arr[j]%2!=0){
                a=arr[n-j-1];
                arr[n-j-1]=arr[j];
                arr[j]=a;
            }
        }
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}