package Factories;
import UnitTypes.Unit;
import UnitTypes.Queen;

public class FactoryOfQueen extends FactoryOfUnit {

    @Override
    public Unit create(int x, int y) {
        return new Queen(x, y);
    }
}
