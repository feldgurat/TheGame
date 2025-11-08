package Factories;
import UnitTypes.Unit;
import UnitTypes.Horse;

public class FactoryOfHorse extends FactoryOfUnit {

    @Override
    public Unit create(int x, int y) {
        return new Horse(x, y);
    }


}
