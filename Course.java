import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Course {
    String courseName;
    String teacherName;
    int year;
    
    List<Student> enrolledStudents;
    
    public Course(String courseName, String teacherName, int year) {
        this.courseName = courseName;
        this.teacherName = teacherName;
        this.year = year;
        this.enrolledStudents = new ArrayList<>();
    }

   
    public void enroll(Student student) {
        if (student != null) {
            this.enrolledStudents.add(student);
            System.out.println(student.firstName + " inscrito en " + this.courseName);
        }
    }
   
    public void unEnroll(Student student) {
        boolean removed = this.enrolledStudents.remove(student);

        if (removed) {
            System.out.println(student.firstName + " ha sido desinscrito de " + this.courseName);
        } else {
            System.out.println("Error: " + student.firstName + " no estaba inscrito en " + this.courseName);
        }
    }
  
    public int countStudents() {
        return this.enrolledStudents.size();
    }

    public void enroll(Student[] students) {
        if (students == null) return;
        
        for (Student student : students) {
            if (student != null) {
                this.enrolledStudents.add(student);
            }
        }
        System.out.println(students.length + " estudiantes inscritos en " + this.courseName + ".");
    }
    
    public double calculateAverageGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }

        int totalGradeSum = 0;
        for (Student student : enrolledStudents) {
            totalGradeSum += student.grade;
        }

        return (double) totalGradeSum / enrolledStudents.size();
    }

    public int bestGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0;
        }
        
        int maxGrade = 0;
        for (Student student : enrolledStudents) {
            if (student.grade > maxGrade) {
                maxGrade = student.grade;
            }
        }
        return maxGrade;
    }
 
    public void generateRanking() {
        if (enrolledStudents.isEmpty()) {
            System.out.println("No hay estudiantes para generar un ranking en " + courseName + ".");
            return;
        }

        List<Student> rankingList = new ArrayList<>(enrolledStudents);

        Collections.sort(rankingList, Comparator.comparingInt(s -> s.grade));
        Collections.reverse(rankingList);

        System.out.println("\n--- RANKING de " + courseName + " ---");
        for (int i = 0; i < rankingList.size(); i++) {
            Student s = rankingList.get(i);
            System.out.printf("%d. %s %s (Nota: %d)\n", (i + 1), s.firstName, s.lastName, s.grade);
        }
    }
    
    public void showAboveAverageStatus() {
        double average = calculateAverageGrade();
        System.out.printf("\n--- Estado sobre el Promedio (Promedio: %.2f) ---\n", average);

        if (enrolledStudents.isEmpty()) {
            System.out.println("No hay estudiantes para calcular el estado.");
            return;
        }

        for (Student student : enrolledStudents) {
            if (student.grade >= average) {
                System.out.println(student.firstName + " (" + student.grade + ") está por encima o igual al promedio.");
            } else {
                System.out.println(student.firstName + " (" + student.grade + ") está por debajo del promedio.");
            }
        }
    }
 }