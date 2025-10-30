import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {
    private static final String URL = "jdbc:mysql://localhost:3306/statementsdb";
    private static final String USER = "root";
    private static final String PASSWORD = "jessie2006";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n--- Student CRUD Menu ---");
                System.out.println("1. Insert");
                System.out.println("2. Update");
                System.out.println("3. Delete");
                System.out.println("4. Display");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> insertStudent(conn, sc);
                    case 2 -> updateStudent(conn, sc);
                    case 3 -> deleteStudent(conn, sc);
                    case 4 -> displayStudents(conn);
                    case 5 -> System.exit(0);
                    default -> System.out.println("Invalid choice!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // INSERT
    private static void insertStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Course: ");
        String course = sc.next();

        String query = "INSERT INTO students (name, age, course) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) inserted.");
        }
    }

    // UPDATE
    private static void updateStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new Course: ");
        String newCourse = sc.next();

        String query = "UPDATE students SET course = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newCourse);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) updated.");
        }
    }

    // DELETE
    private static void deleteStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) deleted.");
        }
    }

    // DISPLAY
    private static void displayStudents(Connection conn) throws SQLException {
        String query = "SELECT * FROM students";
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nID\tName\tAge\tCourse");
            while (rs.next()) {
                System.out.printf("%d\t%s\t%d\t%s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"));
            }
        }
    }
}