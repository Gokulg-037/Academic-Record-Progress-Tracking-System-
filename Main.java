import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== Student Performance Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }


    static void addStudent() {

        try {

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];

            System.out.println("Enter 5 Subject Marks:");

            for (int i = 0; i < 5; i++) {

                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = sc.nextInt();
            }

            sc.nextLine();

            Student s = new Student(name, marks);

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students "
                    + "(name, subject1, subject2, subject3, subject4, subject5, total, average, grade, result) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.name);

            for (int i = 0; i < 5; i++) {
                ps.setInt(i + 2, s.marks[i]);
            }

            ps.setInt(7, s.total);
            ps.setDouble(8, s.average);
            ps.setString(9, s.grade);
            ps.setString(10, s.result);

            ps.executeUpdate();

            System.out.println("Student Added Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\n---------------------------");

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));

                System.out.println("Marks: "
                        + rs.getInt("subject1") + " "
                        + rs.getInt("subject2") + " "
                        + rs.getInt("subject3") + " "
                        + rs.getInt("subject4") + " "
                        + rs.getInt("subject5"));

                System.out.println("Total: " + rs.getInt("total"));
                System.out.println("Average: " + rs.getDouble("average"));
                System.out.println("Grade: " + rs.getString("grade"));
                System.out.println("Result: " + rs.getString("result"));
            }

            if (!found) {
                System.out.println("No records found.");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

   
    static void searchStudent() {

        try {

            System.out.print("Enter Student Name to Search: ");
            String name = sc.nextLine();

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students WHERE LOWER(name) = LOWER(?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nStudent Found!");

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));

                System.out.println("Marks: "
                        + rs.getInt("subject1") + " "
                        + rs.getInt("subject2") + " "
                        + rs.getInt("subject3") + " "
                        + rs.getInt("subject4") + " "
                        + rs.getInt("subject5"));

                System.out.println("Total: " + rs.getInt("total"));
                System.out.println("Average: " + rs.getDouble("average"));
                System.out.println("Grade: " + rs.getString("grade"));
                System.out.println("Result: " + rs.getString("result"));

            } else {

                System.out.println("Student Not Found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
