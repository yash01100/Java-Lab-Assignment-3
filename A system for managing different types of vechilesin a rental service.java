  import java.sql.*;
  import java.util.Scanner;
  
  /**
   * GradeManager class for managing students and grades using JDBC.
   * Includes menu-driven interface.
   * Student: Yash Raj, Roll No: 2401010008, Program: B.Tech. CSE Core, Faculty: Lucky Verma
   */
  public class GradeManager {
      private Connection connection;
      private final String URL = "jdbc:mysql://localhost:3306/studentdb";  // Update for H2: "jdbc:h2:~/studentdb"
      private final String USER = "root";  // Update as needed
      private final String PASSWORD = "password";  // Update as needed
      
      // Constructor: Establish connection
      public GradeManager() {
          try {
              Class.forName("com.mysql.cj.jdbc.Driver");  // For H2: "org.h2.Driver"
              connection = DriverManager.getConnection(URL, USER, PASSWORD);
              System.out.println("Connected to database.");
          } catch (ClassNotFoundException | SQLException e) {
              System.out.println("Connection failed: " + e.getMessage());
          }
      }
      
      // Add Student
      public void addStudent() {
          Scanner scanner = new Scanner(System.in);
          System.out.print("Enter Student Name: ");
          String name = scanner.nextLine();
          String sql = "INSERT INTO students (name) VALUES (?)";
          try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
              ps.setString(1, name);
              ps.executeUpdate();
              ResultSet rs = ps.getGeneratedKeys();
              if (rs.next()) {
                  System.out.println("Student added with ID: " + rs.getInt(1));
              }
          } catch (SQLException e) {
              System.out.println("Error adding student: " + e.getMessage());
          }
      }
      
      // Add Grade
      public void addGrade() {
          Scanner scanner = new Scanner(System.in);
          System.out.print("Enter Student ID: ");
          int studentId = scanner.nextInt();
          scanner.nextLine();  // Consume newline
          System.out.print("Enter Subject: ");
          String subject = scanner.nextLine();
          System.out.print("Enter Grade (0-100): ");
          double grade = scanner.nextDouble();
          if (grade < 0 || grade > 100) {
              System.out.println("Invalid grade.");
              return;
          }
          String sql = "INSERT INTO grades (student_id, subject, grade) VALUES (?, ?, ?)";
          try (PreparedStatement ps = connection.prepareStatement(sql)) {
              ps.setInt(1, studentId);
              ps.setString(2, subject);
              ps.setDouble(3, grade);
              ps.executeUpdate();
              System.out.println("Grade added.");
          } catch (SQLException e) {
              System.out.println("Error adding grade: " + e.getMessage());
          }
      }
      
      // Calculate GPA
      public void calculateGPA() {
          Scanner scanner = new Scanner(System.in);
          System.out.print("Enter Student ID: ");
          int studentId = scanner.nextInt();
          String sql = "SELECT AVG(grade) AS gpa FROM grades WHERE student_id = ?";
          try (PreparedStatement ps = connection.prepareStatement(sql)) {
              ps.setInt(1, studentId);
              ResultSet rs = ps.executeQuery();
              if (rs.next()) {
                  double gpa = rs.getDouble("gpa");
                  System.out.println("GPA: " + (gpa > 0 ? gpa : "No grades found"));
              }
          } catch (SQLException e) {
              System.out.println("Error calculating GPA: " + e.getMessage());
          }
      }
      
      // Display Students
      public void displayStudents() {
          String sql = "SELECT * FROM students";
          try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
              while (rs.next()) {
                  System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name"));
              }
          } catch (SQLException e) {
              System.out.println("Error displaying students: " + e.getMessage());
          }
      }
      
      // Display Grades
      public void displayGrades() {
          String sql = "SELECT s.name, g.subject, g.grade FROM students s JOIN grades g ON s.id = g.student_id";
          try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
              while (rs.next()) {
                  System.out.println("Student: " + rs.getString("name") + ", Subject: " + rs.getString("subject") + ", Grade: " + rs.getDouble("grade"));
              }
          } catch (SQLException e) {
              System.out.println("Error displaying grades: " + e.getMessage());
          }
      }
      
      // Close connection
      public void close() {
          try {
              if (connection != null) connection.close();
          } catch (SQLException e) {
              System.out.println("Error closing connection: " + e.getMessage());
          }
      }
      
      // Main Menu
      public void mainMenu() {
          Scanner scanner = new Scanner(System.in);
          int choice;
          do {
              System.out.println("\nStudent Grade Management System");
              System.out.println("1. Add Student");
              System.out.println("2. Add Grade");
              System.out.println("3. Calculate GPA");
              System.out.println("4. Display Students");
              System.out.println("5. Display Grades");
              System.out.println("6. Exit");
              System.out.print("Enter your choice: ");
              choice = scanner.nextInt();
              switch (choice) {
                  case 1: addStudent(); break;
                  case 2: addGrade(); break;
                  case 3: calculateGPA(); break;
                  case 4: displayStudents(); break;
                  case 5: displayGrades(); break;
                  case 6: close(); System.out.println("Exiting..."); break;
                  default: System.out.println("Invalid choice.");
              }
          } while (choice != 6);
          scanner.close();
      }
      
      // Main Method
      public static void main(String[] args) {
          GradeManager manager = new GradeManager();
          manager.mainMenu();
      }
  }
  
