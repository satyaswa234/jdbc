import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/students_schema"; // Change DB name
    private static final String USER = "root"; // Your MySQL username
    private static final String PASSWORD = "root"; // Your MySQL password

    public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);

                try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
                    System.out.println("✅ Connected to Database!");

                    while (true) {
                        System.out.println("\n--- Student Management System ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. View Students");
                        System.out.println("3. Update Student Marks");
                        System.out.println("4. Delete Student");
                        System.out.println("5. Exit");
                        System.out.print("Enter choice: ");
                        int choice = sc.nextInt();

                        switch (choice) {
                            case 1 -> addStudent(conn, sc);
                            case 2 -> viewStudents(conn);
                            case 3 -> updateStudent(conn, sc);
                            case 4 -> deleteStudent(conn, sc);
                            case 5 -> {
                                System.out.println("👋 Exiting...");
                                return;
                            }
                            default -> System.out.println("❌ Invalid choice, try again.");
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

           private static void addStudent(Connection conn, Scanner sc) throws SQLException{

              String sql="INSERT INTO  students(id,name,marks,contNumber) VALUES(?,?,?,?)";
              try(PreparedStatement pstmt=conn.prepareStatement(sql)){
                  System.out.println("Enter ID");
                  int id=sc.nextInt();
                  sc.nextLine();
                  System.out.println("Enter NAME");
                  String name= sc.nextLine();
                  System.out.println("Enter MARKS");
                  int marks=sc.nextInt();
                  sc.nextLine();
                  System.out.println("Enter CONTACT NUMBER");
                  int contNumber=sc.nextInt();


                  pstmt.setInt(1,id);
                  pstmt.setString(2,name);
                  pstmt.setInt(3,marks);
                  pstmt.setLong(4,contNumber);

                  int rows=pstmt.executeUpdate();
                  System.out.println( rows +"Student added successfully");
              }
           }

           private static void  viewStudents(Connection conn) throws SQLException{
           String sql="SELECT * FROM students";
           try(Statement stmt=conn.createStatement();
           ResultSet rs= stmt.executeQuery(sql)){
              System.out.println( "Students List" );
               System.out.println("ID | NAME  | MARKS  | CONTACT");
               System.out.println("=============");
               while(rs.next()){
                   System.out.println(rs.getInt("id")+" | "+
                           rs.getString("name")+" | "+
                           rs.getInt("marks")+" | "+
                           rs.getDouble("contNumber")
                           );
               }
           }
           }

           private static void  updateStudent(Connection conn, Scanner sc)throws SQLException{
          String sql="UPDATE students SET MARKS=? WHERE ID=?";
          try(PreparedStatement pstmt=conn.prepareStatement(sql)){
              System.out.println("Enter your ID to Update");
              int id=sc.nextInt();
              sc.nextLine();
              System.out.println("Enter new Marks");
              int marks=sc.nextInt();
              sc.nextLine();
               pstmt.setInt(1,marks);
               pstmt.setInt(2,id);

               int rows= pstmt.executeUpdate();
               if(rows > 0) {
                   System.out.println("Student updated Successfully");
               }else
                   System.out.println("Student ID not Found");
          }
           }

           private static void deleteStudent(Connection conn,Scanner sc)throws SQLException{
            String sql="DELETE FROM students WHERE ID=?";
            try(PreparedStatement pstmt=conn.prepareStatement(sql)){
                System.out.println("Enter Student ID to Delete");
                int id=sc.nextInt();
                sc.nextLine();

                pstmt.setInt(1,id);
                int rows= pstmt.executeUpdate();
                if(rows > 0) {
                    System.out.println("Student deleted Successfully");
                }else
                    System.out.println("Student ID not Found");
            }
           }

}
