import java.util.Scanner;
public class ChakravyuhaTcs {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int matrix[][]=new int[n][n];
        int num=1;
        int pp=1;//Power points
        for(int r=0;r<(n+1)/2;r++){
            for(int c=r;c<n-r;c++)//Fill Top rows
                {
                matrix[r][c]=num++;
            }
            for(int c=r+1;c<n-r;c++)//Fill Right columns
                {
                matrix[c][n-r-1]=num++;
            }
            for(int c=n-r-2;c>=r;c--)//Fill Bottom rows
            {
                matrix[n-r-1][c]=num++;
            }
            for(int c=n-r-2;c>r;c--)//Fill first col
                {
                matrix[c][r]=num++;
            }

        }
        //Display Spiral pattern -Zoho
        for(int r=0;r<n;r++){
            for(int c=0;c<n;c++){
                System.out.print(matrix[r][c]+"\t");
            }
            System.out.println();
        }
        System.out.println("(0,0)");
        for(int r=0;r<n;r++){
            for(int c=0;c<n;c++){
                if(matrix[r][c]%11==0){
                    pp++;//Power Point
                    System.out.println("("+r+","+c+")");
                }
            }
        }System.out.println("Total power Points:"+pp);
    }
}
