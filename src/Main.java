import java.awt.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    private static Connection con;
    static String instructorID = "";
    static int year = 0;
    private static HashMap<Integer,String> departments;
    public static void main(String[] args) {
        departments = new HashMap<>();
        departments.put(1,"Biology");
        departments.put(2,"Comp. Sci.");
        departments.put(3,"Elec. Eng.");
        departments.put(4,"Finance");
        departments.put(5,"History");
        departments.put(6,"Music");
        departments.put(7,"Physics");

        con = connectToDatabase();
        processMainMenu();
    }

    /**
     * Create database connection
     * @return
     */
    public static Connection connectToDatabase(){
        try{
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/java_university", "root", "root");
            return con;
        }catch (Exception exception){
            System.out.println("Error: " + exception.getMessage());
            return null;
        }
    }

    /**
     * process the main menu
     */
    public static void processMainMenu(){
        Scanner scanner = new Scanner(System.in);
        System.out.println(getMenu());
        System.out.print("Your Selection: ");
        processMainMenu(scanner.nextInt());
    }

    /**
     * Process the tables menu
     */
    private static void processTablesMenu(){
        Scanner scanner = new Scanner(System.in);
        System.out.println(showTablesMenu());
        System.out.print("Your Selection: ");
        int userOption = scanner.nextInt();
        try {
            String tableContent = selectTableDetails(displayTables(userOption));
            System.out.println(tableContent);
        } catch (SQLException e) {
//            throw new RuntimeException(e);
            System.out.println("Error Processing : " + e.getMessage());
        }
        processMainMenu();
    }

    /**
     * Display the tables menu
     * @return
     */
    public static String showTablesMenu(){
        StringBuilder tablesMenu = new StringBuilder();
        tablesMenu.append("Select from the following tables\n")
                .append("1. Advisor\n")
                .append("2. Classroom\n")
                .append("3. Course\n")
                .append("4. Department\n")
                .append("5. Instructor\n")
                .append("6. Prereq\n")
                .append("7. Section\n")
                .append("8. Student\n")
                .append("9. Takes\n")
                .append("10. Teaches\n")
                .append("11. Time Slot\n");
        return tablesMenu.toString();
    }

    /**
     * Display the tables
     * @param userOption
     * @return
     */
    private static String displayTables(int userOption){
        switch (userOption){
            case 1://advisor table
                return "advisor";
            case 2://classroom table
                return "classroom";
            case 3://course table
                return "course";
            case 4://department table
                return "department";
            case 5://instructor table
                return "instructor";
            case 6://prereq table
                return "prereq";
            case 7://section table
                return "section";
            case 8://student table
                return "student";
            case 9://takes table
                return "takes";
            case 10://teaches table
                return "teaches";
            case 11://time slot table
                return "time_slot";
            default:
                return "";
        }
    }

    /**
     * Select table details from the menu
     * @param tableName
     * @return
     * @throws SQLException
     */
    private static String selectTableDetails(String tableName) throws SQLException {
        StringBuilder output = new StringBuilder();

        String selectFromTable = "SELECT * FROM "+tableName;

        Statement statement = con.createStatement();

        boolean autoCommit = con.getAutoCommit();
        ResultSet resultSet = null;
        try {
            con.setAutoCommit(false);
            resultSet = statement.executeQuery(selectFromTable);

            ResultSetMetaData rsmd = resultSet.getMetaData();
            int columnNumbers = rsmd.getColumnCount();

            output.append(tableName.toUpperCase()).append(" Table").append("\n");

            for (int i = 1; i <= columnNumbers; i++) {
                if (i > 1) output.append("\t");
                output.append(rsmd.getColumnName(i));
            }

            output.append("\n");
            while (resultSet.next()){
                for (int i = 1; i <= columnNumbers; i++) {
                    if (i > 1) output.append("\t");
                    String columnValue = resultSet.getString(i);
                    output.append(columnValue);
                }
                output.append("\n");
            }
            con.commit();
        } catch (SQLException exc) {
            System.out.println(exc.getMessage());
            con.rollback();
        } finally {
            con.setAutoCommit(autoCommit);
        }
        return output.toString();
    }

    /**
     * Process the main menu
     * @param userOption
     */
    public static void processMainMenu(int userOption){
        switch (userOption){
            case 1://show tables menu
                processTablesMenu();
                break;
            case 2://insert to instructors table menu
                processInsertMenu();
                break;
            case 3://select menu for classes for given instructor
                processSelectInstructorClassesMenu();
                break;
            case 4://menu to add instructor classes
                processInsertInstructorClassesMenu();
                break;
            default://invalid selection
                System.out.println("Invalid user option");
                processMainMenu();
                break;
        }
    }


    /**
     * String that details the main menu
     * @return
     */
    public static String getMenu(){
        StringBuilder menuString = new StringBuilder();
        menuString.append("\t\tUniversity Database").append("\n")
                .append("1. Show Tables\n")
                .append("2. Insert to Instructors table\n")
                .append("3. Select Instructor classes\n")
                .append("4. Add instructor class\n")
                .append("");
        return menuString.toString();
    }

    /**
     * Process menu that handles the insertion of the instructor classes details
     */
    private static void processInsertInstructorClassesMenu(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Add instructor class details");
        System.out.print("Instructor ID: ");
        instructorID = scanner.nextLine();
        System.out.print("Course ID: ");
        String courseID = scanner.nextLine();
        System.out.print("Section ID: ");
        int sectionID = scanner.nextInt();
        System.out.print("Semester: ");
        String semester = scanner.nextLine();
        scanner.next();
        System.out.print("Year: ");
        year = scanner.nextInt();
        System.out.print("Building: ");
        String building = scanner.nextLine();
        scanner.next();
        System.out.print("Room Number: ");
        int roomNumber = scanner.nextInt();
        System.out.print("Time Slot ID: ");
        String timeSlotID = scanner.nextLine();
        scanner.next();


        Section section = new Section(courseID,semester,building,timeSlotID,sectionID,year,roomNumber);
        try {
            insertInstructorClassRecord(new Teaches(instructorID,courseID,semester,sectionID,year),section);
        } catch (SQLException e) {
            System.out.println("Error Processing: " + e.getMessage());
        }
        processMainMenu();
    }

    /**
     * insert record for instructor classes
     * @param teaches
     * @param section
     * @throws SQLException
     */
    private static void insertInstructorClassRecord(Teaches teaches,Section section) throws SQLException {
        String insertSql = "INSERT INTO teaches(ID,course_id,sec_id,semester,year) VALUES(?,?,?,?,?)";
        String insertSectionTable = "INSERT INTO section(course_id,sec_id,semester,year,building,room_number,time_slot_id) VALUES(?,?,?,?,?,?,?)";
        System.out.println(insertSectionTable);
        PreparedStatement sectionStatement = con.prepareStatement(insertSectionTable);
        try {
            con.setAutoCommit(false);
//            sectionStatement.setString(1, section.getCourseID());
//            sectionStatement.setInt(2,section.getSectionID());
//            sectionStatement.setString(3,section.getSemester());
//            sectionStatement.setInt(4,section.getYear());
//            sectionStatement.setString(5,section.getBuilding());
//            sectionStatement.setInt(6,section.getRoomNumber());
//            sectionStatement.setString(7,section.getTimeSlotID());

            sectionStatement.setString(1,"CS-101");
            sectionStatement.setString(2,"2");
            sectionStatement.setString(3,"Fall");
            sectionStatement.setInt(4,year);
            sectionStatement.setString(5,"Taylor");
            sectionStatement.setString(6,"3128");
            sectionStatement.setString(7,"B");
            sectionStatement.execute();
            con.commit();
        }catch (SQLException e){
            System.out.println("error in here");
            System.out.println("Error Processing: " + e.getMessage());
            con.rollback();
        }

        PreparedStatement preparedStatement = con.prepareStatement(insertSql);
        try {
            con.setAutoCommit(false);
            preparedStatement.setString(1,instructorID);
            preparedStatement.setString(2,"CS-101");
            preparedStatement.setString(3,"2");
            preparedStatement.setString(4,"Fall");
            preparedStatement.setInt(5,year);

            preparedStatement.execute();

            con.commit();
        }catch (SQLException e){
            System.out.println("Error Processing: " + e.getMessage());
            con.rollback();
        }finally {
            con.setAutoCommit(true);
        }
    }

    /**
     * handle the menu that selects instructor classes
     */
    private static void processSelectInstructorClassesMenu(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter instructor ID: ");
        int instructorID = scanner.nextInt();

        try {
            selectInstructorRecords(instructorID);
        } catch (SQLException e) {
            System.out.println("Error Processing: " + e.getMessage());
        }
        processMainMenu();
    }

    /**
     * Select instructor records from the database
     * @param instructorID
     * @throws SQLException
     */
    private static void selectInstructorRecords(int instructorID) throws SQLException {
        String selectInstructorClasses = "SELECT course_id,sec_id FROM teaches WHERE ID = ? and semester = \"Fall\" and year = 2022;";

        PreparedStatement preparedStatement = con.prepareStatement(selectInstructorClasses);
        boolean autoCommit = con.getAutoCommit();
        ResultSet resultSet = null;
        StringBuilder output = new StringBuilder();

        try {
            con.setAutoCommit(false);
            preparedStatement.setInt(1,instructorID);

            resultSet = preparedStatement.executeQuery();

            ResultSetMetaData rsmd = resultSet.getMetaData();
            int columnNumbers = rsmd.getColumnCount();

            output.append("Current Instructor Classes").append("\n");

            for (int i = 1; i <= columnNumbers; i++) {
                if (i > 1) output.append("\t");
                output.append(rsmd.getColumnName(i));
            }

            output.append("\n");
            while (resultSet.next()){
                for (int i = 1; i <= columnNumbers; i++) {
                    if (i > 1) output.append("\t");
                    String columnValue = resultSet.getString(i);
                    output.append(columnValue);
                }
                output.append("\n");
            }
            con.commit();
        }catch (SQLException sqlException){
            System.out.println("Error Processing: " + sqlException.getMessage());
        }
    }

    /**
     * Process insert menu
     */
    private static void processInsertMenu(){
        StringBuilder departments = new StringBuilder();
        departments.append("\t1. Biology\n")
                .append("\t2. Comp. Sci.\n")
                .append("\t3. Elec. Eng.\n")
                .append("\t4. Finance\n")
                .append("\t5. History\n")
                .append("\t6. Music\n")
                .append("\t7. Physics\n");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter details to insert");
        System.out.print("1. ID: ");
        String id = scanner.nextLine();
        System.out.print("2. Name: ");
        String name = scanner.nextLine();
        System.out.println("3. Department Name: ");
        System.out.println("\tSelect Option: \n" + departments.toString());
        System.out.print("User selection: ");
        String departmentName = selectDepartmentName(scanner.nextInt());
        System.out.print("3. Salary: ");
        double salary = scanner.nextDouble();

        Instructor instructor = new Instructor(id,name,departmentName,salary);
        try {
            insertRecordToInstructorsTable(instructor);
        } catch (SQLException e) {
            System.out.println("Error Message: Failed adding instructor. " + e.getMessage());
        }
        processMainMenu();
    }

    /**
     * Select department name
     * @param userOption
     * @return
     */
    private static String selectDepartmentName(int userOption){
        return departments.get(userOption);
    }

    /**
     * Insert record to instructors table
     * @param instructor
     * @throws SQLException
     */
    private static void insertRecordToInstructorsTable(Instructor instructor) throws SQLException {
        String insertToInstructorTable = "INSERT INTO instructor(ID,name,dept_name,salary) VALUES (?,?,?,?)";

        PreparedStatement preparedStatement = con.prepareStatement(insertToInstructorTable);
        boolean autoCommit = con.getAutoCommit();
        ResultSet resultSet = null;

        try {
            con.setAutoCommit(false);
            preparedStatement.setString(1,instructor.getId());
            preparedStatement.setString(2,instructor.getName());
            preparedStatement.setString(3,instructor.getDepartment_name());
            preparedStatement.setDouble(4,instructor.getSalary());

            preparedStatement.execute();

            con.commit();
        }catch (SQLException sqlException){
            System.out.println("Error Processing: " + sqlException.getMessage());
        }
    }
}