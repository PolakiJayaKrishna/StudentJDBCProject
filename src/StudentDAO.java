import java.util.List;

public interface StudentDAO {

    public void addStudent(Student student);

    public List<Student> getAllStudents();

    public Student getStudentById(int id);

    public Student getStudentByRegNo(long regNo);

    public void updateMarks(int id , int marks);

    public void updateDepartment(int id , String department);

    public void deleteStudent(int id);

    public boolean existByRegNo(long regNo);

    public List<Student> findByDepartment(String Department);

}
