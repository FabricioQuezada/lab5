import java.util.ArrayList;
import java.util.GregorianCalendar;

public class Campeonato {
    public static void main(String[] args) {
        ArrayList<CocheDeCarreras> auto = new ArrayList<>();



        auto.add(new PrototipoLM(true, "Toyota", "123",325));
        auto.add(new PrototipoLM(false, "Honda", "321",320));


        auto.add(new GranTurismo(32, "Toyota", "123",325));
        auto.add(new GranTurismo(40, "Honda", "321",320));

        for (CocheDeCarreras c : auto ) {




        }

    }





}
