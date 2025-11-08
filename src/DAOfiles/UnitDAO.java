package DAOfiles;

import Factories.*;
import UnitTypes.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class UnitDAO {
    //ArrayList<UnitTypes.Unit> units = new ArrayList<>();//unit controller
    public static ArrayList<Unit> getUnits()
    {
        ArrayList<Unit> units = new ArrayList<>();


        try {
            Class.forName("org.h2.Driver").newInstance();
            Connection conn = DriverManager.getConnection("jdbc:h2:tcp://localhost/~/mygame", "sa", "");
            Statement st = conn.createStatement();
            ResultSet result;
//            st.execute("INSERT INTO units (x,y,name) VALUES ( 1, 2,'UnitTypes.Rook')");
//            st.execute("INSERT INTO units (x,y,name) VALUES ( 2, 5,'UnitTypes.Queen')");
//            st.execute("INSERT INTO units (x,y,name) VALUES ( 6, 3,'UnitTypes.Horse')");

            result = st.executeQuery("SELECT * FROM units");
            while (result.next()) {
                int id = result.getInt(1);
                int x = result.getInt(2);
                int y = result.getInt(3);

                String type = result.getString(4);

                Unit unit;
                if ("Rook".equalsIgnoreCase(type)) {
                    unit = new Rook(x, y);
                }
                else if ("Queen".equalsIgnoreCase(type)) {
                    unit = new Queen(x, y);
                }
                else if ("Horse".equalsIgnoreCase(type)) {
                    unit = new Horse(x, y);
                }
                else if ("Bishop".equalsIgnoreCase(type)) {
                    unit = new Bishop(x, y);
                }
                else
                {
                    unit = new Queen(x, y);
                }
                units.add(unit);
            }

        } catch (Exception e) {
            e.printStackTrace();
            units.add(new FactoryOfRook().create(0,3));
            units.add(new FactoryOfBishop().create(6, 0));
            units.add(new FactoryOfQueen().create(3, 7));
            units.add(new FactoryOfHorse().create(4, 7));
        }

        return units;
    }
}
