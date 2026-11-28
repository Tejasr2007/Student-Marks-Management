
import java.sql.*;
import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/marks_db";
        String user = "root";
        String pass = "root";

        Scanner sc = new Scanner(System.in);

        try {
            // Connection
            Connection con = DriverManager.getConnection(
                url, user, pass);

            System.out.println("Database Connected!");

            // Insert Student Marks
            System.out.print("Enter Mark ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Student ID: ");
            int sid = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            String result;

            if (marks >= 35) {
                result = "Pass";
            } else {
                result = "Fail";
            }

            String q = "INSERT INTO student_marks VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, id);
            ps.setInt(2, sid);
            ps.setString(3, subject);
            ps.setInt(4, marks);
            ps.setString(5, result);

            ps.executeUpdate();

            System.out.println("Marks Inserted Successfully!");

            // Display All Marks
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM student_marks");

            System.out.println("\nAll Student Marks:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getInt(2) + " " +
                    rs.getString(3) + " " +
                    rs.getInt(4) + " " +
                    rs.getString(5));
            }

            // Search Using Student ID
            System.out.print("\nEnter Student ID: ");
            int searchId = sc.nextInt();

            String q1 = "SELECT * FROM student_marks WHERE student_id=?";

            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setInt(1, searchId);

            ResultSet rs1 = ps1.executeQuery();

            boolean found = false;

            while (rs1.next()) {
                found = true;
                System.out.println("Subject: " + rs1.getString(3));
                System.out.println("Marks: " + rs1.getInt(4));
                System.out.println("Result: " + rs1.getString(5));
            }

            if (!found) {
                System.out.println("Student Not Found!");
            }

            // Students Scored More Than 80
            ResultSet rs2 = st.executeQuery(
                "SELECT * FROM student_marks WHERE marks > 80");

            System.out.println("\nStudents Scored Above 80:");

            while (rs2.next()) {
                System.out.println(
                    rs2.getInt(2) + " " +
                    rs2.getString(3) + " " +
                    rs2.getInt(4));
            }

            // Failed Students
            ResultSet rs3 = st.executeQuery(
                "SELECT * FROM student_marks WHERE marks < 35");

            System.out.println("\nFailed Students:");

            while (rs3.next()) {
                System.out.println(
                    rs3.getInt(2) + " " +
                    rs3.getString(3) + " " +
                    rs3.getInt(4));
            }

            // Update Student Marks
            System.out.print("\nEnter Student ID to Update: ");
            int updateId = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int newMarks = sc.nextInt();

            String newResult;

            if (newMarks >= 35) {
                newResult = "Pass";
            } else {
                newResult = "Fail";
            }

            String q2 = "UPDATE student_marks SET marks=?, result=? WHERE student_id=?";

            PreparedStatement ps2 = con.prepareStatement(q2);

            ps2.setInt(1, newMarks);
            ps2.setString(2, newResult);
            ps2.setInt(3, updateId);

            int count = ps2.executeUpdate();

            if (count > 0) {
                System.out.println("Marks Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

            // Highest Marks
            ResultSet rs4 = st.executeQuery(
                "SELECT MAX(marks) FROM student_marks");

            if (rs4.next()) {
                System.out.println("\nHighest Marks: " + rs4.getInt(1));
            }

            // Close Connection
            rs4.close();
            rs3.close();
            rs2.close();
            rs1.close();
            rs.close();
            ps2.close();
            ps1.close();
            ps.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
