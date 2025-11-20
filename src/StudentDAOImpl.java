import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAOImpl implements StudentDAO{

    private Connection con;
    public StudentDAOImpl(Connection con){
        this.con = con;
    }


    @Override
    public void addStudent(Student student){
        String sql = "INSERT INTO students(name , regNo , section, department, marks) VALUES (?,?,?,?,?)";

        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, student.getName());
            ps.setLong(2, student.getRegNo());
            ps.setString(3, student.getSection());
            ps.setString(4, student.getDepartment());
            ps.setInt(5, student.getMarks());

            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (SQLException e){
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    @Override
    public List<Student> getAllStudents(){
        List<Student> students = new ArrayList<>();

        String sql = "SELECT  id, name, regNo, section, department, marks FROM students";
        try(PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setRegNo(rs.getLong("regNo"));
                s.setSection(rs.getString("section"));
                s.setDepartment(rs.getString("department"));
                s.setMarks(rs.getInt("marks"));
                students.add(s);
            }
        }
        catch(SQLException e){
                System.out.println("Error fetching students: " + e.getMessage());
            }
        return students;
    }

    @Override
    public Student getStudentById(int id){
        String sql = "SELECT id , name , regNo , section , department , marks FROM students WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            try (ResultSet rs = ps.executeQuery();) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setRegNo(rs.getLong("regNo"));
                    s.setSection(rs.getString("section"));
                    s.setDepartment(rs.getString("department"));
                    s.setMarks(rs.getInt("marks"));
                    return s;
                }
            }
        }catch(SQLException e){
            System.out.println("Error fetching students: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Student getStudentByRegNo(long regNo){
        String sql = "SELECT id, name, regNo, section , department, marks FROM students where regNo = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setLong(1 , regNo);
            try (ResultSet rs = ps.executeQuery();) {

                if(rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setRegNo(rs.getLong("regNo"));
                    s.setSection(rs.getString("section"));
                    s.setDepartment(rs.getString("department"));
                    s.setMarks(rs.getInt("marks"));
                    return s;
                }
            }
        }catch(SQLException e){
            System.out.println("Error fetching students: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void updateMarks(int id , int marks){
        String sql = "UPDATE students SET marks = ? WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1 , marks);
            ps.setInt(2 , id);
            ps.executeUpdate();
            System.out.println("Marks updated successfully!");

        }catch (SQLException e){
            System.out.println("Error While updating the students marks: " + e.getMessage());
        }
    }

    @Override
    public void updateDepartment(int id , String department){
        String sql = "UPDATE students SET department = ? WHERE  id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,department);
            ps.setInt(2,id);
            ps.executeUpdate();
            System.out.println("Department Updated Successfully!");
        }catch(SQLException e){
            System.out.println("Error While Updating the Department: " +e.getMessage());
        }
    }

    @Override
    public void deleteStudent(int id){
        String sql = "DELETE FROM students WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1 , id);
            ps.executeUpdate();
            System.out.println("Successfully Deleted!");
        }catch(SQLException e){
            System.out.println("Error While Delete the Student: " + e.getMessage());
        }
    }

    @Override
    public boolean existByRegNo(long regNo){
        String sql = "SELECT id FROM students WHERE regNo = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setLong(1 , regNo);
            try(ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return true;
            }
        }catch(SQLException e){
            System.out.println("Error While Finding the RegNo: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Student> findByDepartment(String department){
        List<Student> students = new ArrayList<>();
        String sql = "SELECT id , name, regNo , section, department , marks FROM students WHERE department = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1 , department);
            try(ResultSet rs = ps.executeQuery();){
                while(rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setRegNo(rs.getLong("regNo"));
                    s.setSection(rs.getString("section"));
                    s.setDepartment(rs.getString("department"));
                    s.setMarks(rs.getInt("marks"));
                    students.add(s);
                }
            }
        }catch (SQLException e){
            System.out.println("Error While Finding with Department: " + e.getMessage());
        }
        return students;
    }
}
