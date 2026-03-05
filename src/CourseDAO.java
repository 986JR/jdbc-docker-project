import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public void insertCourse(Course course) {
        String sql = "INSERT INTO course(courseName) VALUES(?);";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,course.getCourseName());
            ps.executeUpdate();
            System.out.println("Course Inserted Successfully");
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<Course> getAllCourses() {
        String sql = "SELECT * FROM course";
        List<Course> courseList = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs =ps.executeQuery();

            while (rs.next()) {
                courseList.add( new Course(
                        rs.getInt("id"),
                        rs.getString("courseName")));
                System.out.println();
            }

            con.close();

        }catch (SQLException e){
            e.printStackTrace();
        }
        System.out.println("done");
        return courseList;
    }

    public void updateCourse(Course course) {
        String sql = "UPDATE course SET courseName=? WHERE id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,course.getCourseName());
            ps.setInt(2,course.getId());
            ps.executeUpdate();
            System.out.println("Course Updated Succellfully");
            con.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCourse(int id){
        String sql = "DELETE FROM course WHERE id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("Course Deleted Successfully");
            con.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void batchInsert(List<Course> courseList) {
        String sql = "INSERT INTO course(courseName) VALUES(?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            for(Course c:courseList){
                ps.setString(1,c.getCourseName());
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch Insert successfully");
            con.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void batchUpdate(List<Course> courseList) {
        String sql = "UPDATE course SET courseName=? WHERE id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            for(Course c:courseList){
                ps.setString(1,c.getCourseName());
                ps.setInt(2,c.getId());
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch Updates, Successfully");
            con.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
