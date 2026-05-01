package Factories;

import UnitTypes.Unit;
import UnitTypes.Rook;

public class FactoryOfRook extends FactoryOfUnit {

    @Override
    public Unit create(int x, int y) {
        return new Rook(x, y);
    }

}