public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();

        service.addStudent(new Student(1, "Alice", 20, "Computer Science"));
        service.addStudent(new Student(2, "Bob", 22, "Mathematics"));
        service.addStudent(new Student(3, "Charlie", 21, "Physics"));

        System.out.println("\n--- All Students ---");
        service.displayAllStudents();
    }
}