import java.time.LocalDate;
import java.time.Period;

public class Validator {
    public static boolean isValiDate(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            int age = Period.between(date,LocalDate.now()).getYears();
            return age >= 15 && age <=110;
        } catch (Exception e) {
            return false;
        }
    }
    public static boolean isValiGPA(double gpa){
        return gpa >= 0.0 && gpa <=10.0;
    }
    public static boolean isValiMajor(String major){

        return major.equals("CNTT") || major.equals("KTPM");
    }
    public static boolean isValiStudentId(String id, String major){

        if (!id.matches("\\d{10}")){
            return false;
        }
        if (major.equals("CNTT")){
            return id.startsWith("455105");
        }
        if (major.equals("KTPM")){
            return id.startsWith("465119");
        }
        return false;
    }
    public static String normalizeName(String name){

        String[] arr = name.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String s : arr){
            sb.append(Character.toUpperCase(s.charAt(0))).append(s.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }
}