package DAOfiles;


import MapItems.Instrument;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class InstrumentsDAO {
    //ArrayList<UnitTypes.Unit> units = new ArrayList<>();//unit controller
    public static ArrayList<Instrument> getInstruments()
    {
        ArrayList<Instrument> instruments = new ArrayList<>();


        try {
            Class.forName("org.h2.Driver").newInstance();
            Connection conn = DriverManager.getConnection("jdbc:h2:tcp://localhost/~/mygame", "sa", "");
            Statement st = conn.createStatement();
            ResultSet result;

            result = st.executeQuery("SELECT * FROM INSTRUMENTS ");
            while (result.next()) {

                int x = result.getInt(2);
                int y = result.getInt(3);
                int ins_id = result.getInt(4);

                instruments.add(new Instrument(x,y,ins_id));
            }
        } catch (Exception e) {
            e.printStackTrace();
            instruments.add(new Instrument(1,1,Instrument.SHOVEL));
        }

        return instruments;
    }
}
