public class question_1{
    public static void main(String[] args) {
        if(args.length==0)
        {
            System.out.println("Enter the numbers");
        }else{
            int max=Integer.MIN_VALUE;
            for(int i=0;i<args.length;i++)
            {
                if(Integer.parseInt(args[i])>max)
                {
                    max=Integer.parseInt(args[i]);
                }
            }
            System.out.println("Maximum number is : "+max);
        }
    }
}
