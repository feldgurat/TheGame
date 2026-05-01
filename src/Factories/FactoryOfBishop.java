package Factories;
import UnitTypes.Unit;
import UnitTypes.Bishop;

public class FactoryOfBishop extends FactoryOfUnit {

    @Override
    public Unit create(int x, int y) {
        return new Bishop(x, y);
    }
}
