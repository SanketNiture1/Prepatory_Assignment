import java.util.HashSet;
import java.util.Set;

public class question13 {
    public static void main(String[] args) {
        String []s={"Manas","Ram","Manas","Max","Aman","Aman"};
        Set<String>set=new HashSet<>();
        for(int i=0;i<s.length;i++)
        {
            if(set.contains(s[i]))
            {
                System.out.println(s[i]);
            }else{
                set.add(s[i]);
            }
        }

    }
}
