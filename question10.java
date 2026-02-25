import java.util.Arrays;
import java.util.Scanner;

public class question10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String []nameOfStudents=new String[10];
        for(int i=0;i<10;i++)
        {
            nameOfStudents[i]=sc.nextLine();

        }
        Arrays.sort(nameOfStudents);
        for(int i=0;i<10;i++)
        {
            System.out.println(nameOfStudents[i]);
        }

    }
}
