 class Employee{
    String firstName;
    String lastName;
    double monthlySalary;

    Employee(String firstName,String lastName,double monthlySalary){
        this.firstName=firstName;
        this.lastName=lastName;
        this.monthlySalary=monthlySalary;
    }

    void setSalary(double percent)
    {
       this.monthlySalary=this.monthlySalary+this.monthlySalary*(percent/100);
    }

    void display()
    {
        System.out.println("Name : "+firstName+" "+lastName);
        System.out.println("Annual Salary : "+monthlySalary*12);
    }

}

public class question11 {
    public static void main(String[] args) {
        Employee e1=new Employee("Manas", "pokhiyal", 40000.00);
        Employee e2=new Employee("Ram", "Lakhan", 50000);
        
        e1.display();
        e2.display();

        e1.setSalary(10);
        e2.setSalary(10);
        System.out.println();

        System.out.println("After 10% raise");
        System.out.println();
        e1.display();
        e2.display();
    }
}
