import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connected to MySQL successfully!");
            StudentDAOImpl dao = new StudentDAOImpl(con);

            while (true) {
                printMenu();
                String choice = sc.nextLine().trim();

                switch (choice) {
                    case "1": // Add student
                        System.out.print("Name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("RegNo (digits): ");
                        long regNo = Long.parseLong(sc.nextLine().trim());

                        System.out.print("Section: ");
                        String section = sc.nextLine().trim();

                        System.out.print("Department: ");
                        String department = sc.nextLine().trim();

                        System.out.print("Marks (int): ");
                        int marks = Integer.parseInt(sc.nextLine().trim());

                        Student newStudent = new Student(name, regNo, section, department, marks);
                        dao.addStudent(newStudent);
                        break;

                    case "2": // Get all students
                        List<Student> all = dao.getAllStudents();
                        if (all.isEmpty()) System.out.println("No students found.");
                        else all.forEach(System.out::println);
                        break;

                    case "3": // Get student by ID
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        Student byId = dao.getStudentById(id);
                        System.out.println(byId == null ? "Not found." : byId);
                        break;

                    case "4": // Get student by RegNo
                        System.out.print("Enter RegNo: ");
                        long rno = Long.parseLong(sc.nextLine().trim());
                        Student byReg = dao.getStudentByRegNo(rno);
                        System.out.println(byReg == null ? "Not found." : byReg);
                        break;

                    case "5": // Update marks
                        System.out.print("Enter ID: ");
                        int uid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New marks: ");
                        int umarks = Integer.parseInt(sc.nextLine().trim());
                        dao.updateMarks(uid, umarks);
                        break;

                    case "6": // Update department
                        System.out.print("Enter ID: ");
                        int did = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New department: ");
                        String ddept = sc.nextLine().trim();
                        dao.updateDepartment(did, ddept);
                        break;

                    case "7": // Delete student
                        System.out.print("Enter ID to delete: ");
                        int delId = Integer.parseInt(sc.nextLine().trim());
                        dao.deleteStudent(delId);
                        break;

                    case "8": // Exist by RegNo
                        System.out.print("Enter RegNo: ");
                        long exReg = Long.parseLong(sc.nextLine().trim());
                        System.out.println(dao.existByRegNo(exReg) ? "Exists" : "Does not exist");
                        break;

                    case "9": // Find by department
                        System.out.print("Enter department: ");
                        String dept = sc.nextLine().trim();
                        List<Student> deptList = dao.findByDepartment(dept);
                        if (deptList.isEmpty()) System.out.println("No students in " + dept);
                        else deptList.forEach(System.out::println);
                        break;

                    case "0": // Exit
                        System.out.println("Exiting. Goodbye.");
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }

                System.out.println(); // blank line for readability
            }

        } catch (SQLException e) {
            System.out.println("DB connection failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input: " + e.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println("===== StudentJDBC Menu =====");
        System.out.println("1. Add student");
        System.out.println("2. Get all students");
        System.out.println("3. Get student by ID");
        System.out.println("4. Get student by RegNo");
        System.out.println("5. Update marks");
        System.out.println("6. Update department");
        System.out.println("7. Delete student");
        System.out.println("8. Exist by RegNo");
        System.out.println("9. Find by department");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }
}
