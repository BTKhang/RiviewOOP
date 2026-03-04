import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void add(Student s) throws Exception {
        String sql = "INSERT INTO student VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getId());
            ps.setString(2, s.getFullName());
            ps.setDate(3, Date.valueOf(s.getBirthDate()));
            ps.setString(4, s.getMajor());
            ps.setDouble(5, s.getGpa());
            ps.setString(6, s.getClassName());
            ps.executeUpdate();
        }
    }

    public void delete(String id) throws Exception {
        String sql = "DELETE FROM student WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
    }

    public void update(Student s) throws Exception {
        String sql = "UPDATE student SET full_name=?, birth_date=?, major=?, gpa=?, class_name=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getFullName());
            ps.setDate(2, Date.valueOf(s.getBirthDate()));
            ps.setString(3, s.getMajor());
            ps.setDouble(4, s.getGpa());
            ps.setString(5, s.getClassName());
            ps.setString(6, s.getId());
            ps.executeUpdate();
        }
    }

    private List<Student> query(String sql, Object param) throws Exception {
        List<Student> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            if (param != null)
                ps.setObject(1, param);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getString("id"),
                        rs.getString("full_name"),
                        rs.getDate("birth_date").toLocalDate(),
                        rs.getString("major"),
                        rs.getDouble("gpa"),
                        rs.getString("class_name")
                ));
            }
        }
        return list;
    }

    public List<Student> getAll() throws Exception {
        return query("SELECT * FROM student", null);
    }

    public List<Student> getByClass(String c) throws Exception {
        return query("SELECT * FROM student WHERE class_name=?", c);
    }

    public List<Student> getByMajor(String m) throws Exception {
        return query("SELECT * FROM student WHERE major=?", m);
    }

    public List<Student> getByMonth(int month) throws Exception {
        return query("SELECT * FROM student WHERE MONTH(birth_date)=?", month);
    }

    public List<Student> sortByGPA() throws Exception {
        return query("SELECT * FROM student ORDER BY gpa DESC", null);
    }
}