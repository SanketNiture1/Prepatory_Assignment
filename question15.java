import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class question15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        HashMap<Character,Integer>hash=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==' ')
            {
                continue;
            }

            Character x=s.charAt(i);
            x=Character.toUpperCase(x);
            if(hash.containsKey(x))
            {
                hash.put(x, hash.get(x)+1);
            }else{
                hash.put(x, 1);
            }
        }
        // Collections.sort(hash);
        for(Character x : hash.keySet())

        {
            System.out.println(x+" : "+hash.get(x));
        }


        
    }
}
