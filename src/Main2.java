import java.util.ArrayList;
import java.util.Arrays;

public class Main2 {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        dao.insertStudent(
                new Student("Joshua","Rodgers",22));
     dao.batchInsert(Arrays.asList(
                new Student("Witness","Kivuyo",22),
             new Student("Victoria","Sephania",23),
             new Student("Salleh","Nassor",25)
      ));
dao.getAllStudents().forEach(
        student -> System.out.println(student.getId()
                + " "+student.getFname()+" "+
        student.getLname()+" "+student.getAge()));


dao.deleteStudent(2);
dao.updateStudent(new Student(4,"Joshua","Mwaki",24));
        dao.batchUpdate(Arrays.asList(
                new Student(7,"Witness","Kivuyo",21),
                new Student(9,"Salleh","Khatibu",22)
        ));

        CourseDAO courseDAO = new CourseDAO();
        courseDAO.insertCourse(new Course("OOP in Java "));
        courseDAO.getAllCourses().forEach(
                course -> System.out.println(course.getId()
                        +" "+course.getCourseName()));

        courseDAO.batchInsert(Arrays.asList(
                new Course("SAD"),
                new Course("Linux and Unix Systems"),
                new Course("DSA"),
                new Course("Computational theories")
        ));
        courseDAO.batchUpdate(Arrays.asList(
                new Course(7,"Analysis and Design"),
                new Course(4,"Linus Sytem")
        ));

        courseDAO.deleteCourse(8);
        courseDAO.deleteCourse(9);
        courseDAO.updateCourse(new Course(10,"Theory of Computation"));
    }


}
