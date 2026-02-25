import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double sum=0;
        for(int i=0;i<5;i++)
        {
            int n=sc.nextInt();
            sum+=n;
        }
        sum=sum/5;
        if(sum>=90)
        {
            System.out.println("Grade: Ex");
        }else if(sum>=80)
        {
            System.out.println("Grade: A");
        }else if(sum>=70)
        {
            System.out.println("Grade: B");
        }else if(sum>=60)
        {
            System.out.println("Grade: C");
        }else{
            System.out.println("Grade: F");
        }

    }
}
