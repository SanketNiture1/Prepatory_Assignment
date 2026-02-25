class Student{
    String studentName;
    String rollNo;
    int marks;
    public Student(String studentName, String rollNo, int marks) {
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.marks = marks;
    }
    void display()
    {
        System.out.println("Name  : "+studentName);
        System.out.println("Roll Number  : "+rollNo);
        System.out.println("Total Marks : "+marks);
    }

    
}


public class question8 {
    public static void main(String[] args) {  
        Student s1=new Student("Manas", "101", 90);
        s1.display();
    }
}
