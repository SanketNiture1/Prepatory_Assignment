import java.util.Scanner;

public class question5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the string :  ");
        String s=sc.nextLine();
        int n=s.length();
        int digit=0;
        int Ucase=0;
        int Lcase=0;
        int otherCharacters=0;
        for(int i=0;i<n;i++)
        {   
            char x=s.charAt(i);
            if(x==' ')
            {
                continue;
            }
            if(Character.isUpperCase(x))
            {
                Ucase++;
            }else if(Character.isLowerCase(x))
            {
                Lcase++;
            }else if(x>='0' && x<='9')
            {
                digit++;
            }else{
                otherCharacters++;
            }
        }
        System.out.println("No of UpperCase: " + Ucase);
        System.out.println("No of LowerCase: " + Lcase);
        System.out.println("No of digits: " + digit);
        System.out.println("No of Other Characters: " + otherCharacters);


    }
}
