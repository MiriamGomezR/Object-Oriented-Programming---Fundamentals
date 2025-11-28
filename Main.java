public class Main {
    public static void main(String[] args) {
        
        System.out.println("==================================================");
        System.out.println("           1. LISTA ESTUDIANTES");
        System.out.println("==================================================");
        
        Student student1 = new Student("Miriam", "Gomez", 20251, 74, 1);
        Student student2 = new Student("Arturo", "Gonzalez", 20252, 98, 1);
        Student student3 = new Student("Rafael", "Carbajal", 20253, 50, 1); 
        
        student1.printFullName();
        student2.printFullName();
        student3.printFullName();
        
        System.out.println("\n--- Test de Aprobación y Avance ---");
        System.out.println("Miriam Aprobó? " + student1.isApproved());
        student1.changeYearIfApproved();
        System.out.println("Miriam ahora está en el año: " + student1.year);
        
        System.out.println("\n Arturo Aprobado? " + student2.isApproved());
        student2.changeYearIfApproved();
        System.out.println("Arturo ahora está en el año: " + student2.year);
        
        System.out.println("\n Rafael Aprobado? " + student3.isApproved());
        student3.changeYearIfApproved();
        System.out.println("Rafael ahora está en el año: " + student3.year);
        
        System.out.println("\n==================================================");
        System.out.println("           INSCRIPCIONES");
        System.out.println("==================================================");
        
        Course course1 = new Course("Quimica", "Prof. García", 2025);
        
        course1.enroll(student1);
        course1.enroll(student2);
        
        System.out.println("\n Estudiantes inscritos: " + course1.countStudents());
        
        Student[] newStudents = {
            student3,
            new Student("Omar", "Lopez", 20254, 96, 1),
            new Student("Osvaldo", "Trejo", 20255, 68, 1)
        };
        course1.enroll(newStudents);
        
        System.out.println("Total estudiantes inscritos: " + course1.countStudents());
        
        course1.unEnroll(student2);
        System.out.println("Estudiantes después de desinscripción: " + course1.countStudents());
        
        System.out.println("\n Mejor nota del curso: " + course1.bestGrade());
        
        double avg = course1.calculateAverageGrade();
        System.out.printf("Calificación promedio del curso: %.2f\n", avg); 
        
        course1.generateRanking();
        
        course1.showAboveAverageStatus();
    }
}
