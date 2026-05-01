package DAOfiles;

import UnitTypes.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataBaseConn {
    public static void main(String[] args) {
        try {
            Class.forName("org.h2.Driver").newInstance();
            Connection conn = DriverManager.getConnection("jdbc:h2:tcp://localhost/~/mygame",
                    "sa", "");
            Statement st = conn.createStatement();
            ResultSet result;
            st.execute("INSERT INTO units (x,y,type) VALUES ( 1, 2,'UnitTypes.Rook')");
            st.execute("INSERT INTO units (x,y,type) VALUES ( 2, 5,'UnitTypes.Queen')");
            st.execute("INSERT INTO units (x,y,type) VALUES ( 6, 3,'Knight')");

            result = st.executeQuery("SELECT * FROM units");
            while (result.next()) {
                int id = result.getInt(1);
                int x = result.getInt(2);
                int y = result.getInt(3);
                System.out.println(" "+x+","+y);
                String type = result.getString(4);

                Unit unit;
                if ("UnitTypes.Rook".equalsIgnoreCase(type)) {
                    unit = new Rook(x, y);
                }
                else if ("UnitTypes.Queen".equalsIgnoreCase(type)) {
                    unit = new Queen(x, y);
                }
                else if ("UnitTypes.Horse".equalsIgnoreCase(type)) {
                    unit = new Horse(x, y);
                }
                else if ("UnitTypes.Bishop".equalsIgnoreCase(type)) {
                    unit = new Bishop(x, y);
                }
                else
                {
                    unit = new Queen(x, y);
                }






                // //Class.forName(type).getDeclaredConstructor().newInstance();
                // Class cl = Class.forName(type);

                // Constructor<> constructor = cl.getClass().getDeclaredConstructor(int.class, int.class);

                // UnitTypes.Rook unit = constructor.newInstance(2,2);
                // System.out.println(unit.getX()+","+ unit.getY());
            }
        } catch (Exception e) {
            System.out.println("cringe database");
            e.printStackTrace();
        }
    }
}