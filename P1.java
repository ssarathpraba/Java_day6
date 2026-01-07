import java.util.Scanner;
public class P1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int[5][];//5 rows
        int col,no=1;
        for(int i=0;i<5;i++){
            System.out.print("Enter Col in row "+i+":");
            col=sc.nextInt();
            arr[i]=new int[col];//Only in java
            //dynamic programming
        }
        for(int i=0;i<5;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=no++;
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}