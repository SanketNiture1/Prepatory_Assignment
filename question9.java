import java.util.Scanner;

public class question9 {
    public static String intToBinary(int n)
    {
        String s="";
        if(n==0)
        {
            return "0";
        }else{
            while(n>0)
            {
                int temp=n%2;
                s=temp+s;
                n=n/2;
            }
        }
        return s;
    }
    public String intToOctal(int n)
    {
        String s="";
        if(n==0)
        {
            return "0";
        }else{
            while(n>0)
            {
                int temp=n%8;
                s=temp+s;
                n=n/8;
            }
            return s;
        }
    }
    public  String intToHexa(int n)
    {
        String s="";
        if(n==0)
        {
            return "0";

        }else{
            while(n>0)
            {
                int temp=n%16;
                if(temp<10)
                {
                    s=temp+s;
                }else{
                    s=(char)(temp-10+'A')+s;
                }
                n=n/16;
            }
            return s;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        question9 q=new question9();
        System.out.print("Enter Number : ");
        int n=sc.nextInt();
        System.out.println("Given Number : "+n);
        System.out.println("Binary Equivalent : "+q.intToBinary(n));
        System.out.println("Octal Equivalent : "+q.intToOctal(n));
        System.out.println("HexaDecimal Equivalent : "+q.intToHexa(n));


    }
}
