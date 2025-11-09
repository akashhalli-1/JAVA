class Student{
    int rollno;
    String name;
    int marks;
    Student(){}
    Student(int rn, String name, int m){
        this.rollno = rn;
        this.name = name;
        this.marks = m;
    }
    public void printDetails(){
        System.out.println(rollno + " : " + name + ", " + marks);
    }
}

public class Array2 {
    public static void main(String s[]){
        //Array of objects

        Student s1 = new Student(1, "Akash",89);
        Student s2 = new Student(2, "Akaza",74);
        Student s3 = new Student(3, "Tanjiro",92);

        Student students[] = new Student[3]; //this does not create the objects, we need to create the objects, this just creates an array to hold the references

        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i=0; i<students.length; i++){
            students[i].printDetails();
        }

        //for each loop:
        for(Student stud: students)
            stud.printDetails();
    }
}
