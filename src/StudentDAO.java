import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    //insert
    public void insertStudent(Student student) {
        String sql = "INSERT INTO Student(fname,lname,age) VALUES (?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFname());
            ps.setString(2, student.getLname());
            ps.setInt(3, student.getAge());
            ps.executeUpdate();

            System.out.println("Student Inserted Succesfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //select * from student;
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM Student";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();


            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("fname"),
                        rs.getString("lname"),
                        rs.getInt("age")

                ));

            }
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    //update student
    public void updateStudent(Student student) {
        String sql = "UPDATE Student SET fname=?, lname=? ,age=? WHERE id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getFname());
            ps.setString(2, student.getLname());
            ps.setInt(3,student.getAge());
            ps.setInt(4,student.getId());

            ps.executeUpdate();
            System.out.println("Student updated successfully");

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    //delete
    public void deleteStudent(int id) {
        String sql = "DELETE FROM Student WHERE id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted of ID " + id);
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }

    }

    //batch insert
    public void batchInsert(List<Student> students) {
        String sql = "INSERT INTO Student(fname,lname,age) VALUES (?,?,?) ";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            for(Student s :students) {
                ps.setString(1,s.getFname());
                ps.setString(2,s.getLname());
                ps.setInt(3,s.getAge());
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch insert completed");
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //batch Update
    public void batchUpdate(List<Student> studentList) {
        String sql = "UPDATE Student SET fname=?, lname=?, age=? WHERE id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            for(Student s:studentList) {
                ps.setString(1, s.getFname());
                ps.setString(2, s.getLname());
                ps.setInt(3,s.getAge());
                ps.setInt(4,s.getId());
                ps.addBatch();
            }

            ps.executeBatch();
            con.close();
           // System.out.println("Done");
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}


