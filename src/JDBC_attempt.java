import java.sql.*;



public class JDBC_attempt {

    private static final String URL = "jdbc:oracle:thin:@193.226.34.57:1521/orclpdb.docker.internal";
    private static final String USER = "gilceavam_52";
    private static final String PASSWORD = "stud";

    public static void main(String args[])
    {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to ORACLE database.\n");

            System.out.println("ANGAJATI:\n");
            printALlEmployees(connection);

            System.out.println("Departamente");
            deptInfo(connection);


        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }

    }

    private static void printALlEmployees(Connection connection) throws SQLException
    {
        String sql = "SELECT id_angajat, nume, id_departament FROM angajati_proiect";

        try (PreparedStatement ps =connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()){
            while (rs.next())
            {
                System.out.println(rs.getInt("id_angajat") + " " + rs.getString("nume") + " " + rs.getInt("id_departament"));
            }
        }
    }

    private static void deptInfo(Connection connection) throws SQLException
    {
        String sql = "SELECT  denumire_departament, COUNT(a.ID_departament) as Nr_angajati FROM Angajati_proiect a, Departamente_proiect d WHERE d.ID_departament= a.ID_departament GROUP BY d.denumire_departament";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                System.out.println(rs.getString("denumire_departament") + " " + rs.getInt("Nr_angajati"));
            }
        }
    }
}
