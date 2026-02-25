import java.util.Scanner;

public class question6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("first mateix parameters");
        int r1=sc.nextInt();
        int c1=sc.nextInt();
        System.out.println("Second matrix parameters");
        int r2=sc.nextInt();
        int c2=sc.nextInt();
        if(c1!=r2)
        {
            System.out.println("Matrix multiplication is not possible");
            return;
        }
        
        int A[][]=new int[r1][c1];
        int B[][]=new int[r2][c2];

        System.out.println("Input data for first matrix");
            for(int i=0;i<r1;i++){
                    for(int j=0;j<c1;j++)
                        {
                            A[i][j]=sc.nextInt();
                        }
                }
        System.out.println("Input data for second matrix");
            for(int i=0;i<r2;i++)
            {
                for(int j=0;j<c2;j++)
                {
                    B[i][j]=sc.nextInt();
                }
            }
            
            int res[][]=new int[r1][c2];
            for(int i=0;i<r1;i++)
            {
                for(int j=0;j<c2;j++)
                {
                    for(int k=0;k<r2;k++)
                    {
                        res[i][j]+=A[i][k]*B[k][j];
                    }
                }
            }
            System.out.println("Matrix multiplication ans");
            for(int i=0;i<r1;i++)
            {
                for(int j=0;j<r1;j++)
                {
                    System.out.print(" "+res[i][j]);
                }
                System.out.println();
            }
                
            



        }
    }
