public class Student {
   
    String firstName;
    String lastName;
    int id;
    int grade;
    int year;

    public Student() {
        this.firstName = "N/A";
        this.lastName = "N/A";
        this.id = 0;
        this.grade = 0;
        this.year = 1;
    }

    public Student(String firstName, String lastName, int registration, int grade, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.grade = grade;
        this.year = year;
    }
 
    public Student(String firstName, String lastName, int grade, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = 0;
        this.grade = grade;
        this.year = year;
    }

    public void printFullName() {
        System.out.println("Nombre completo: " + this.firstName + " " + this.lastName);
    }

    public boolean isApproved() {
        return this.grade >= 60;
    }

    public int changeYearIfApproved() {
        if (isApproved()) {
            this.year += 1;
            System.out.println("¡Felicidades, " + this.firstName + "! Aprobaste y avanzas al siguiente curso " + this.year + ".");
        } else {
            System.out.println(this.firstName + " no pasaste el curso (" + this.grade + "/100). Permanece en el año " + this.year + ".");
        }
        return this.year;
    }
    

    public String toString() {
        return "Student{" +
                "name='" + firstName + " " + lastName + '\'' + ", reg=" + id +", grade=" + grade + ", year=" + year + '}';
    }
}
