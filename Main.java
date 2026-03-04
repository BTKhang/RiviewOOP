import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO dao = new StudentDAO();

    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Xóa sinh viên");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Danh sách tất cả");
            System.out.println("5. Danh sách theo lớp");
            System.out.println("6. Danh sách theo ngành");
            System.out.println("7. Sắp xếp theo điểm TB");
            System.out.println("8. Sinh viên sinh theo tháng");
            System.out.println("0. Thoát");

            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1 -> addStudent();
                case 2 -> {
                    System.out.print("Nhập mã SV cần xóa: ");
                    dao.delete(sc.nextLine());
                }
                case 3 -> updateStudent();
                case 4 -> print(dao.getAll());
                case 5 -> {
                    System.out.print("Nhập lớp: ");
                    print(dao.getByClass(sc.nextLine()));
                }
                case 6 -> {
                    System.out.print("Nhập ngành: ");
                    print(dao.getByMajor(sc.nextLine()));
                }
                case 7 -> print(dao.sortByGPA());
                case 8 -> {
                    System.out.print("Nhập tháng (1-12): ");
                    print(dao.getByMonth(Integer.parseInt(sc.nextLine())));
                }
                case 0 -> System.exit(0);
            }
        }
    }

    static void addStudent() throws Exception {
        System.out.print("Mã SV: ");
        String id = sc.nextLine();

        System.out.print("Họ tên: ");
        String name = Validator.normalizeName(sc.nextLine());

        System.out.print("Ngày sinh (yyyy-MM-dd): ");
        String dateStr = sc.nextLine();
        if (!Validator.isValiDate(dateStr)) {
            System.out.println("Ngày sinh không hợp lệ!");
            return;
        }

        System.out.print("Ngành: ");
        String major = sc.nextLine();
        if (!Validator.isValiMajor(major) ||
                !Validator.isValiStudentId(id, major)) {
            System.out.println("Mã SV hoặc ngành không hợp lệ!");
            return;
        }

        System.out.print("Điểm TB: ");
        double gpa = Double.parseDouble(sc.nextLine());
        if (!Validator.isValiGPA(gpa)) {
            System.out.println("Điểm không hợp lệ!");
            return;
        }

        System.out.print("Lớp: ");
        String cls = sc.nextLine();

        dao.add(new Student(id, name,
                LocalDate.parse(dateStr), major, gpa, cls));
    }

    static void updateStudent() throws Exception {
        System.out.print("Nhập mã SV cần sửa: ");
        String id = sc.nextLine();

        System.out.print("Họ tên mới: ");
        String name = Validator.normalizeName(sc.nextLine());

        System.out.print("Ngày sinh mới (yyyy-MM-dd): ");
        String dateStr = sc.nextLine();

        System.out.print("Ngành mới: ");
        String major = sc.nextLine();

        System.out.print("Điểm TB mới: ");
        double gpa = Double.parseDouble(sc.nextLine());

        System.out.print("Lớp mới: ");
        String cls = sc.nextLine();

        dao.update(new Student(id, name,
                LocalDate.parse(dateStr), major, gpa, cls));
    }

    static void print(List<Student> list) {
        for (Student s : list) {
            System.out.println(
                    s.getId() + " | " +
                            s.getFullName() + " | " +
                            s.getBirthDate() + " | " +
                            s.getMajor() + " | " +
                            s.getGpa() + " | " +
                            s.getClassName());
        }
    }
}