package UnitTypes;

import Algorithms.WaveAlg;

public class Horse extends Unit {
    public Horse(int x, int y) {
        super(x, y);
    }
    @Override
    public void setTarget(int cx, int cy)
    {
        this.setPath(new WaveAlg().findHorsePath(this.getMap().getField(), this.getX(), this.getY(), cx, cy));
    }
}
