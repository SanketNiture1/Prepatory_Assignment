import java.util.Scanner;
public class question3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n==1)
        {
            System.out.println("the series is 1");
        }
        else if(n==2)
        {
            System.out.print("the series is 1 1");
        }else{

        System.out.print("the series is 1 1");
        int a[]=new int[n];

        a[0]=1;
        a[1]=1;
        for(int i=2;i<n;i++)
        {
            a[i]=a[i-1]+a[i-2];
            System.out.print(" "+a[i]);
        }
            }
    }
}
