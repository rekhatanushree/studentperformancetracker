import java.sql.*;
import java.util.Scanner;

public class StudentPerformanceTracker {
    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);

            while (true) {
                System.out.println("\n1. Add Student Marks");
                System.out.println("2. View Report Card");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {
                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Subject: ");
                        String subject = sc.nextLine();
                        System.out.print("Marks: ");
                        int marks = sc.nextInt();

                        PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO marks(name, subject, marks) VALUES (?, ?, ?)"
                        );
                        ps.setString(1, name);
                        ps.setString(2, subject);
                        ps.setInt(3, marks);
                        ps.executeUpdate();
                        System.out.println("Marks Added!");
                        break;

                    case 2:
                        System.out.print("Enter Student Name: ");
                        String sname = sc.nextLine();

                        PreparedStatement ps2 = conn.prepareStatement(
                            "SELECT subject, marks FROM marks WHERE name=?"
                        );
                        ps2.setString(1, sname);
                        ResultSet rs = ps2.executeQuery();

                        int total = 0, count = 0;

                        while (rs.next()) {
                            System.out.println(rs.getString("subject") + ": " + rs.getInt("marks"));
                            total += rs.getInt("marks");
                            count++;
                        }

                        if (count > 0) {
                            double avg = total / (double) count;
                            System.out.println("Average: " + avg);
                        } else {
                            System.out.println("No records found.");
                        }
                        break;

                    case 3:
                        System.exit(0);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
